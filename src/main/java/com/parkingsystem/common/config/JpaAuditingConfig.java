package com.parkingsystem.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;



@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class JpaAuditingConfig {
//    @Bean
//    public AuditorAware<Long> auditorProvider() {
//        return () -> {
//            // Lấy ID người dùng đang đăng nhập
//            return Optional.ofNullable(
//                            SecurityContextHolder.getContext().getAuthentication()
//                    )
//                    .filter(Authentication::isAuthenticated)
//                    .filter(auth -> !(auth instanceof AnonymousAuthenticationToken))
//                    .map(Authentication::getPrincipal)
//                    .filter(principal -> principal instanceof CustomUserDetails)
//                    .map(principal -> ((CustomUserDetails) principal).getId());
//        };
//    }
}
