package com.parkingsystem.modules.auth.service;

import com.parkingsystem.common.exception.UnauthorizedException;
import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import com.parkingsystem.modules.account.repository.AccountRepository;
import com.parkingsystem.modules.account.service.AccountService;
import com.parkingsystem.modules.auth.dto.AuthResponse;
import com.parkingsystem.modules.auth.dto.request.LoginRequest;
import com.parkingsystem.modules.auth.dto.request.RefreshTokenRequest;
import com.parkingsystem.modules.auth.dto.request.RegisterRequest;
import com.parkingsystem.modules.refreshtoken.dto.GeneratedToken;
import com.parkingsystem.modules.refreshtoken.entity.enumerate.TokenType;
import com.parkingsystem.modules.refreshtoken.service.RefreshTokenService;
import com.parkingsystem.security.authentication.CustomUserDetails;
import com.parkingsystem.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {
    private static final int MAX_DEVICE_INFO_LENGTH = 500;

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AccountRepository accountRepository;
    private final AccountService accountService;
    private final RefreshTokenService refreshTokenService;

    @Transactional
    public AccountResponse register(RegisterRequest request) {
        return accountService.register(request);
    }

    @Transactional
    public AuthResponse login(LoginRequest request, String deviceInfo) {
        // 1. Xác thực username/password
        String identifier = request.identifier();

        UsernamePasswordAuthenticationToken tokenAuth =
                new UsernamePasswordAuthenticationToken(request.identifier(), request.password());
        Authentication authentication = authenticationManager.authenticate(tokenAuth);

        // 2. Lấy UserDetails từ Authentication
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Account account = Objects.requireNonNull(userDetails).account();

        // 3. Kích hoạt tài khoản nếu đang ở trạng thái INACTIVE
        if (account.getStatus() == AccountStatus.INACTIVE) {
            account.setStatus(AccountStatus.ACTIVE);
            accountRepository.save(account);
        }

        // 4. Generate Access Token & Refresh Token
        String accessToken = jwtService.generateAccessToken(account.getId());
        GeneratedToken refreshToken = refreshTokenService.generateToken(account, truncateDeviceInfo(deviceInfo));

        // 5. Trả AuthResponse
        return new AuthResponse(
                accessToken,
                refreshToken.rawToken(),
                TokenType.BEARER,
                jwtService.getAccessTokenExpiresIn()
        );
    }

    @Transactional
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        GeneratedToken rotated = refreshTokenService.rotateToken(request.refreshToken());
        Account account = rotated.refreshToken().getAccount();
        String accessToken = jwtService.generateAccessToken(account.getId());

        return new AuthResponse(
                accessToken,
                rotated.rawToken(),
                TokenType.BEARER,
                jwtService.getAccessTokenExpiresIn()
        );
    }

    @Transactional
    public void logout(RefreshTokenRequest request) {
        refreshTokenService.revokeToken(request.refreshToken());
    }

    @Transactional
    public void logoutAll() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails userDetails)) {
            throw new UnauthorizedException("Authentication is required");
        }
        refreshTokenService.revokeAllTokensByAccountId(userDetails.getId());
    }

    //======================================================== HELPER ==================================================

    private String truncateDeviceInfo(String deviceInfo) {
        if (deviceInfo == null || deviceInfo.isBlank()) {
            return null;
        }
        String trimmed = deviceInfo.trim();
        return trimmed.length() <= MAX_DEVICE_INFO_LENGTH
                ? trimmed
                : trimmed.substring(0, MAX_DEVICE_INFO_LENGTH);
    }
}
