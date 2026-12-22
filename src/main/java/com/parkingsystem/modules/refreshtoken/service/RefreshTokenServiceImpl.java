package com.parkingsystem.modules.refreshtoken.service;

import com.parkingsystem.common.exception.InvalidRefreshTokenException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.common.exception.UnauthorizedException;
import com.parkingsystem.common.util.TokenHashUtil;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import com.parkingsystem.modules.refreshtoken.dto.GeneratedToken;
import com.parkingsystem.modules.refreshtoken.entity.RefreshToken;
import com.parkingsystem.modules.refreshtoken.repository.RefreshTokenRepository;
import com.parkingsystem.security.config.JwtProperties;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Log4j2
public class RefreshTokenServiceImpl implements RefreshTokenService {
    private final RefreshTokenRepository repository;
    private final JwtProperties jwtProperties;
    @Override
    @Transactional
    public GeneratedToken generateToken(Account account, String deviceInfo) {
        String rawToken = TokenHashUtil.generateRawToken();
        String hashToken = TokenHashUtil.hashToken(rawToken);
        Instant now = Instant.now();

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setAccount(account);
        refreshToken.setCreatedBy(account.getId());
        refreshToken.setTokenHash(hashToken);
        refreshToken.setDeviceInfo(deviceInfo);
        refreshToken.setExpiresAt(now.plusSeconds(getRefreshTokenExpiresIn()));

        RefreshToken savedEntity = repository.save(refreshToken);
        return new GeneratedToken(rawToken, savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public RefreshToken validateToken(String rawToken) {
        if (rawToken == null || rawToken.isBlank()) throw new InvalidRefreshTokenException("Invalid or expired refresh token");
        String hashToken = TokenHashUtil.hashToken(rawToken);
        RefreshToken refreshToken = repository.findByTokenHashAndRemovedAtIsNull(hashToken)
                .orElseThrow(() -> {
                    log.warn("Refresh token không tồn tại hoặc đã bị thu hồi");
                    return new InvalidRefreshTokenException("Invalid or expired refresh token");
                });

        if (refreshToken.getExpiresAt().isBefore(Instant.now())) {
            log.info("Refresh token đã hết hạn cho AccountId: {}", refreshToken.getAccount().getId());
            throw new InvalidRefreshTokenException("Invalid or expired refresh token");
        }

        Account account = refreshToken.getAccount();
        if (!Set.of(AccountStatus.ACTIVE, AccountStatus.INACTIVE).contains(account.getStatus())) {
            throw new UnauthorizedException("Invalid Account");
        }

        return refreshToken;
    }

    @Override
    @Transactional
    public GeneratedToken rotateToken(String rawToken) {

        RefreshToken oldToken = validateToken(rawToken);
        Account account = oldToken.getAccount();
        oldToken.softDelete();
        oldToken.setRemovedBy(account.getId());
        return generateToken(account, oldToken.getDeviceInfo());
    }


    @Override
    @Transactional
    public void revokeToken(String rawToken) {
        if (rawToken == null || rawToken.isBlank()) {
            return;
        }
        String hashToken = TokenHashUtil.hashToken(rawToken);

        repository.findByTokenHashAndRemovedAtIsNull(hashToken).ifPresent(token -> {
            token.softDelete();
            token.setRemovedBy(token.getAccount().getId());
        });
    }

    @Override
    @Transactional
    public void revokeMySession(Long tokenId, Long currentAccountId) {
        revokeSession(tokenId, currentAccountId, currentAccountId);
    }

    @Override
    @Transactional
    public void revokeSession(Long tokenId, Long accountId, Long removedBy) {
        int updatedRows = repository.revokeByIdAndAccountId(
                tokenId,
                accountId,
                removedBy,
                Instant.now()
        );
        if (updatedRows == 0) {
            throw new ResourceNotFoundException("Không tìm thấy phiên đăng nhập");
        }
    }

    @Override
    @Transactional
    public void revokeAllTokensByAccountId(Long accountId) {
        revokeAllTokensByAccountId(accountId, accountId);
    }

    @Override
    @Transactional
    public void revokeAllTokensByAccountId(Long accountId, Long removedBy) {
        repository.revokeAllByAccountId(accountId, removedBy, Instant.now());
    }

    public long getRefreshTokenExpiresIn() {
        return jwtProperties.refreshTokenExpiration() /1000;
    }

}
