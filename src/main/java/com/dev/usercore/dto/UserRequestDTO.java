package com.dev.usercore.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record UserRequestDTO(
        @NotBlank(message = "O nome é necessário para realizar o cadastro")
        @Size(min = 3, max = 120, message = "O nome deve conter entre 3 á 120 caracteres.")
        String name,

        @NotBlank(message = "O email é necessário para realizar o cadastro")
        @Size(min = 3, max = 180, message = "O email deve conter entre 3 á 180 caracteres.")
        @Email(message = "Endereço de email informa incorretamente.")
        String email,

        @NotBlank(message = "A senha é necessário para realizar o cadastro")
        @Size(min = 8, max = 180, message = "A senha deve conter entre 8 á 255 caracteres.")
        String password,

        Instant createdAt,

        Instant updatedAt
) {}
