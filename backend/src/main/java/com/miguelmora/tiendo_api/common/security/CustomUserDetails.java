package com.miguelmora.tiendo_api.common.security;

import com.miguelmora.tiendo_api.auth.UserRole;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class CustomUserDetails implements UserDetails {

    @Getter private final UUID id;
    @Getter private final UUID tenantId;
    private final String username;
    private final String passwordHash;
    @Getter private final UserRole role;
    private final List<? extends GrantedAuthority> authorities;

    public CustomUserDetails(UUID id, UUID tenantId, String username, String passwordHash, UserRole role, List<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.tenantId = tenantId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.authorities = authorities;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {return this.authorities; }

    @Override
    public @Nullable String getPassword() { return this.passwordHash; }

    @Override
    public String getUsername() { return this.username; }

}

