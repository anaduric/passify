package com.example.passify.user.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.passify.user.model.entity.Role;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    @NotBlank(message = "E-Mail darf nicht leer sein!")
    @Email(message = "E-Mail muss ein gültiges Format haben!")
    private String email;

    @NotBlank(message = "Passwort darf nicht leer sein!")
    @Size(min = 6, max = 100, message = "Passwort muss zwischen 6 und 100 Zeichen lang sein!")
    private String password;

    @NotBlank(message = "Vorname darf nicht leer sein!")
    @Size(min = 2, max = 50, message = "Vorname muss zwischen 2 und 50 Zeichen lang sein!")
    private String firstName;

    @NotBlank(message = "Nachname darf nicht leer sein!")
    @Size(min = 2, max = 50, message = "Nachname muss zwischen 2 und 50 Zeichen lang sein!")
    private String lastName;

    @NotNull(message = "Rolle muss angegeben werden!")
    private Role role;
}