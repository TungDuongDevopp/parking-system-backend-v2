package com.parkingsystem.security.authentication;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


@Getter
@RequiredArgsConstructor
@NullMarked
public class CustomUserDetails  implements UserDetails {
    private final Account account;
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority(
                        "ROLE_" + account.getRole().getName()
                )
        );
    }

    @Override
    public @Nullable String getPassword() {
        return account.getPassword();
    }

    @Override
    public String getUsername() {
        return account.getUsername();
    }

    public Long getId() {
        return account.getId();
    }

    @Override
    public boolean isAccountNonLocked() {
        AccountStatus status = account.getStatus();
        return status != AccountStatus.LOCKED && status != AccountStatus.BANNED;
    }

    @Override
    public boolean isEnabled() {
        AccountStatus status = account.getStatus();
        return status == AccountStatus.ACTIVE || status == AccountStatus.INACTIVE;
    }
}
