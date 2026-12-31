package com.sakibkhan.projectshimanto.entity;

import com.sakibkhan.projectshimanto.entity.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
public class AppUser implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email", nullable = false, unique = true)
    @Size(min = 3, max = 50)
    @Email
    private String email;

    @Size(min = 6, max =20)
    @Column(nullable = false, name = "password")
    private String password;

    @Column(nullable = false, name = "first_name")
    @Size(min = 3, max = 20)
    private String firstName;

    @Size(min = 3, max = 20)
    @Column(name = "last_name")
    private String lastName;

    @Size(min = 11, max = 11)
    @Column(nullable = false, name = "phone")
    private String phone;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(nullable = false , columnDefinition = "boolean default true")
    private boolean enabled;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.toString()));
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }
}
