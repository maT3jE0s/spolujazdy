package com.example.demo.model;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

/**
 * Represents an application user.
 * Stores authentication details, personal information, role and status flags.
 * 
 * @author Matej Mecar
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    private String name;
    private String phone;
    private String password;

    @Builder.Default
    private boolean banned = false;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String photo;

    public enum Role {
        USER,
        DRIVER,
        ADMIN,
        BANNED
    }
}
