package com.parkingsystem.common.config;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import com.parkingsystem.modules.account.repository.AccountRepository;
import com.parkingsystem.modules.role.entity.Role;
import com.parkingsystem.modules.role.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

@Slf4j
@Component
@RequiredArgsConstructor
@EnableConfigurationProperties(BootstrapAdminProperties.class)
public class BootstrapAdminRunner implements ApplicationRunner {

    private static final String ADMIN_ROLE_NAME = "ADMIN";

    private final BootstrapAdminProperties properties;
    private final AccountRepository accountRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final TransactionTemplate transactionTemplate;

    @Override
    public void run(ApplicationArguments args) {
        if (!properties.enabled()) {
            log.info("Bootstrap admin is disabled");
            return;
        }

        validateConfiguration();

        try {
            transactionTemplate.executeWithoutResult(status -> createAdminIfAbsent());
        } catch (DataIntegrityViolationException ex) {
            log.warn("Bootstrap admin creation skipped due to concurrent initialization or duplicate constraint: {}",
                    ex.getMostSpecificCause().getMessage());
        }
    }

    private void createAdminIfAbsent() {
        if (accountRepository.existsByRole_NameIgnoreCaseAndStatusNot(ADMIN_ROLE_NAME, AccountStatus.DELETED)) {
            log.info("Admin account already exists, skipping bootstrap");
            return;
        }

        Role adminRole = roleRepository.findByNameIgnoreCaseAndRemovedAtIsNull(ADMIN_ROLE_NAME)
                .orElseThrow(() -> new IllegalStateException(
                        "Role ADMIN not found in database. Ensure Flyway seed migration has run."));

        String username = StringUtils.trim(properties.username());
        String email = StringUtils.normalizeLower(properties.email());

        if (accountRepository.existsByUsernameAndStatusNot(username, AccountStatus.DELETED)) {
            throw new IllegalStateException(
                    "Cannot bootstrap admin: username '" + username + "' is already in use");
        }
        if (accountRepository.existsByEmailAndStatusNot(email, AccountStatus.DELETED)) {
            throw new IllegalStateException(
                    "Cannot bootstrap admin: email '" + email + "' is already in use");
        }

        Account admin = new Account();
        admin.setUsername(username);
        admin.setPassword(passwordEncoder.encode(properties.password()));
        admin.setEmail(email);
        admin.setStatus(AccountStatus.ACTIVE);
        admin.setRole(adminRole);

        accountRepository.saveAndFlush(admin);
        log.info("Bootstrap admin account '{}' created successfully", username);
    }

    private void validateConfiguration() {
        if (isBlank(properties.username())
                || isBlank(properties.password())
                || isBlank(properties.email())) {
            throw new IllegalStateException(
                    "Bootstrap admin is enabled, but APP_BOOTSTRAP_ADMIN_USERNAME, "
                            + "APP_BOOTSTRAP_ADMIN_PASSWORD, and APP_BOOTSTRAP_ADMIN_EMAIL must all be configured");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
