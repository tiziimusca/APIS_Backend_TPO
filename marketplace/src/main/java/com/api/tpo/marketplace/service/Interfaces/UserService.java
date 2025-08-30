package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.UserRequestDTO;
import com.api.tpo.marketplace.entity.dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO dto);

    UserResponseDTO getUserById(Long id);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUser(Long id, UserRequestDTO dto);

    void deleteUser(Long id);
}
