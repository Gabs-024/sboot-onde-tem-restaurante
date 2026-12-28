package com.fiap.ondetemrestaurante.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Entity
@Table(name = "users")
@EntityListeners(AuditingEntityListener.class)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String login;
    private String password;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    @Embedded
    private Address address;

    @LastModifiedDate
    private LocalDateTime lastModifiedAt;

    public void updateProfile(String name, String email, String login,
                              UserType userType, Address address) {
        this.name = name;
        this.email = email;
        this.login = login;
        this.userType = userType;
        this.address = address;
    }

    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }
}
