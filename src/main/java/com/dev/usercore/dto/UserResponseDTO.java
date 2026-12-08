package com.dev.usercore.dto;

import com.dev.usercore.entity.User;

import java.time.Instant;

public record UserResponseDTO(
        Long id,
        String name,
        String email,
        String password,
        Instant createdAt,
        Instant updatedAt
) {
    public UserResponseDTO toResponseDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
