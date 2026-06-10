package com.example.passify.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "Email darf nicht leer sein!")
    @Email(message = "Email muss ein gültiges Format haben!")
    private String email;

    @NotBlank(message = "Passwort darf nicht leer sein!")
    private String password;
}