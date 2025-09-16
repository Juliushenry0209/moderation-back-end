package com.example.moderation.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class CustomUserDetails implements UserDetails {

    private final AppUserDetails appUserDetails;

    public CustomUserDetails(AppUserDetails appUserDetails) {
        this.appUserDetails = appUserDetails;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Assuming Role enum has a name() method
        return Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_" + appUserDetails.getRole().name())
        );
    }

    @Override
    public String getPassword() {
        return appUserDetails.getPassword();
    }

    @Override
    public String getUsername() {
        return appUserDetails.getEmail(); // email as username
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // You can customize this based on your app logic
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // You can customize this based on your app logic
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // You can customize this based on your app logic
    }

    @Override
    public boolean isEnabled() {
        return true; // You can customize this based on your app logic
    }

    // Optional: expose the underlying AppUserDetails if needed
    public AppUserDetails getAppUserDetails() {
        return appUserDetails;
    }
}
