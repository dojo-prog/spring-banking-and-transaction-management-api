package com.doj0.bank_management_api.security.user_detail.model;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.doj0.bank_management_api.security.permission.entity.Permission;
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.entity.RolePermission;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.entity.UserRole;
import com.doj0.bank_management_api.security.user.enums.UserStatus;

import lombok.Getter;

@Getter
public class CustomUserDetails implements UserDetails {

    private final User user;
    private final Set<GrantedAuthority> authorities;

    public CustomUserDetails(User user) {
        this.user = user;
        this.authorities = loadAuthorities(user);
    }

    private static Set<GrantedAuthority> loadAuthorities(User user) {

        Set<GrantedAuthority> authorities = new HashSet<>();

        for (UserRole userRole : user.getUserRoles()) {

            Role role = userRole.getRole();

            authorities.add(
                new SimpleGrantedAuthority(
                    "ROLE_" + role.getName()
                )
            );

            for (RolePermission rolePermission : role.getRolePermissions()) {

                Permission permission = rolePermission.getPermission();

                authorities.add(
                    new SimpleGrantedAuthority(
                        permission.getName()
                    )
                );

            }
        }

        return Set.copyOf(authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return user.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

   @Override
   public boolean isAccountNonLocked() {
      return user.getStatus() != UserStatus.LOCKED;
   }

   @Override
   public boolean isCredentialsNonExpired() {
      return true;
   }

   @Override
   public boolean isEnabled() {
      return user.getStatus() == UserStatus.ACTIVE;
   }
}
