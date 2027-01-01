package com.example.user_service.entity;

import com.example.user_service.enums.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "users-micro")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String firstName;
    private String lastName;
    @Column(unique = true)
    private String email;//this email has to be unique for each user
    private int age;//this should have a check for age greater than 18

    @Enumerated(EnumType.STRING)
    private Gender gender;//this should have a check male or female or other
    private String phoneNumber;
    private LocalDateTime createdAt;//this should be set to current date and time automatically and not be provided by user

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
//what should the entity class look like then
//@valid annotation

