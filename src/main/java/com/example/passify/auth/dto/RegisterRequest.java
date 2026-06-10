package com.example.passify.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Email darf nicht leer sein!")
    @Email(message = "Email muss ein gültiges Format haben!")
    private String email;

    @NotBlank(message = "Passwort darf nicht leer sein!")
    @Size(min = 6, message = "Passwort muss mindestens 6 Zeichen lang sein!")
    private String password;

    @NotBlank(message = "Vorname darf nicht leer sein!")
    private String firstName;

    @NotBlank(message = "Nachname darf nicht leer sein!")
    private String lastName;
}