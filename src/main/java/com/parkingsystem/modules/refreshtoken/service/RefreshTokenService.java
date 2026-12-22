package com.parkingsystem.modules.refreshtoken.service;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.refreshtoken.dto.GeneratedToken;
import com.parkingsystem.modules.refreshtoken.entity.RefreshToken;

public interface RefreshTokenService {
    GeneratedToken generateToken(Account account, String deviceInfo);

    RefreshToken validateToken(String rawToken);

    GeneratedToken rotateToken(String rawToken);

    void revokeToken(String rawToken);

    void revokeMySession(Long tokenId, Long currentAccountId);

    void revokeSession(Long tokenId, Long accountId, Long removedBy);

    void revokeAllTokensByAccountId(Long accountId);

    void revokeAllTokensByAccountId(Long accountId, Long removedBy);
}
