package com.lk.tms.auth;

import lombok.Builder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Builder
public record TmsUserDetails(
        String username,
        String password,
        List<Long> roleIds
) implements UserDetails {

    public TmsUserDetails {
        roleIds = roleIds == null ? List.of() : List.copyOf(roleIds);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roleIds.stream()
                .map(id -> new SimpleGrantedAuthority("ROLE_" + id))
                .toList();
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
