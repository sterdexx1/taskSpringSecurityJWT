package com.project.taskSpringSecurityJWT.entity;

import com.project.taskSpringSecurityJWT.enums.UserRoleEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Data
@Table(name = "user")
public class MyUser implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    @NotBlank(message = "The name must be filled in")
    private String name;

    @Column(name = "password")
    @NotBlank(message = "The password must be filled in")
    private String password;

    @Column(name = "email")
    @NotBlank(message = "The email must be filled in")
    @Email
    private String email;

    @Column(name = "role")
    @NotNull(message = "The role must be filled in")
    @Enumerated(EnumType.STRING)
    private UserRoleEnum role;

    @Transient
    private Integer countLoginAttempt = 0;
    @Transient
    private boolean isLocked = false;


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !isLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.toString()));
    }

    @Override
    public String getUsername() {
        return name;
    }

}
