package com.example.springboot103.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true)
    private String username;

    private String password;

    private String email;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "account_role", // Name of the join table
            joinColumns = @JoinColumn(name = "account_id"), // Foreign key column for AccountEntity
            inverseJoinColumns = @JoinColumn(name = "role_name") // Foreign key column for RoleEntity
    )
    private Set<RoleEntity> roles = new HashSet<>();
}
