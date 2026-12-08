package com.dev.usercore.service;

import com.dev.usercore.dto.UserRequestDTO;
import com.dev.usercore.dto.UserResponseDTO;
import com.dev.usercore.entity.User;
import com.dev.usercore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private final UserRepository userRepository;

    @Transactional
    public UserResponseDTO registerUser(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(dto.password());
        user.setCreatedAt(dto.createdAt());
        user.setUpdatedAt(dto.updatedAt());

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getPassword(),
                savedUser.getCreatedAt(),
                savedUser.getUpdatedAt()
        );
    }
}
