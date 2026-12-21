package com.parkingsystem.common.config;

import com.parkingsystem.security.authentication.CustomUserDetails;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;


@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class JpaAuditingConfig {
    @Bean
    public AuditorAware<Long> auditorProvider() {
        return () -> {
            // Lấy ID người dùng đang đăng nhập
            return Optional.ofNullable(
                            SecurityContextHolder.getContext().getAuthentication()
                    )
                    .filter(Authentication::isAuthenticated)
                    .filter(auth -> !(auth instanceof AnonymousAuthenticationToken))
                    .map(Authentication::getPrincipal)
                    .filter(principal -> principal instanceof CustomUserDetails)
                    .map(principal -> ((CustomUserDetails) principal).getId());
        };
    }
}
