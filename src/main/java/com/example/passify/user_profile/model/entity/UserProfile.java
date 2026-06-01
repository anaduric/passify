package com.example.passify.user_profile.model.entity;

import com.example.passify.country.model.entity.Currency;
import com.example.passify.user.model.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(columnDefinition = "TEXT")
    private String profilePictureUrl;

    @Column(length = 10)
    private Currency preferredCurrency;

    @Column(nullable = false)
    private Boolean emailAlertsEnabled = false;
}