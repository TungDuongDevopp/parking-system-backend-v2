package com.parkingsystem.common.util;

import com.parkingsystem.common.exception.UnauthorizedException;
import com.parkingsystem.security.authentication.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class UserDetailUtil {
    private UserDetailUtil(){}
    public static CustomUserDetails getCurrentUserDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails userDetails)) {
            throw new UnauthorizedException("Authentication is required");
        }
        return userDetails;
    }
}
