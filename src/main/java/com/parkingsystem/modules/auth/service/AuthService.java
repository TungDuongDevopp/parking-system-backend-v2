package com.parkingsystem.modules.auth.service;

import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import com.parkingsystem.modules.account.repository.AccountRepository;
import com.parkingsystem.modules.account.service.AccountService;
import com.parkingsystem.modules.auth.dto.AuthResponse;
import com.parkingsystem.modules.auth.dto.request.LoginRequest;
import com.parkingsystem.modules.auth.dto.request.RegisterRequest;
import com.parkingsystem.modules.auth.entity.TokenType;
import com.parkingsystem.security.authentication.CustomUserDetails;
import com.parkingsystem.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AccountRepository accountRepository;
    private final AccountService accountService;

    public AccountResponse register(RegisterRequest request) {
        return accountService.register(request);
    }

    @Transactional
    public AuthResponse login(LoginRequest request) {
        // 1. Xác thực username/password
        UsernamePasswordAuthenticationToken tokenAuth =
                new UsernamePasswordAuthenticationToken(request.username(), request.password());
        Authentication authentication = authenticationManager.authenticate(tokenAuth);

        // 2. Lấy UserDetails từ Authentication
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Account account = userDetails.getAccount();

        // 3. Kích hoạt tài khoản nếu đang ở trạng thái INACTIVE
        if (account.getStatus() == AccountStatus.INACTIVE) {
            account.setStatus(AccountStatus.ACTIVE);
            accountRepository.save(account);
        }

        // 4. Generate Access Token
        String accessToken = jwtService.generateAccessToken(account.getId());

        // 5. Trả AuthResponse
        return new AuthResponse(accessToken, TokenType.BEARER, jwtService.getAccessTokenExpiresIn());
    }
}
