package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.UserRequestDTO;
import com.api.tpo.marketplace.entity.dto.UserResponseDTO;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Interfaces.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDTO createUser(UserRequestDTO dto) {
        try {
            User user = new User();
            user.setName(dto.getName());
            user.setSurname(dto.getSurname());
            user.setProphilePhoto(dto.getProphilePhoto());
            user.setEmail(dto.getEmail());
            user.setPassword(dto.getPassword()); // encriptar con BCrypt
            user.setBirthDate(dto.getBirthDate());
            user.setRole(dto.getRole());
            user.setVerification(dto.getVerification());

            if (userRepository.existsByEmail(dto.getEmail())) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Email is already registered.");
            }

            if (dto.getBirthDate() != null) {
                java.time.LocalDate today = java.time.LocalDate.now();
                java.time.Period age = java.time.Period.between(dto.getBirthDate(), today);
                if (age.getYears() < 18) {
                    throw new org.springframework.web.server.ResponseStatusException(
                            org.springframework.http.HttpStatus.BAD_REQUEST,
                            "User must be at least 18 years old.");
                }
            }

            User saved = userRepository.save(user);
            return mapToResponse(saved);
        } catch (org.springframework.dao.DataIntegrityViolationException ex) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Email is already registered.");
        }
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    @Override
    public Page<UserResponseDTO> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {
        // Validate age only if birthDate provided
        if (dto.getBirthDate() != null) {
            java.time.LocalDate today = java.time.LocalDate.now();
            java.time.Period age = java.time.Period.between(dto.getBirthDate(), today);
            if (age.getYears() < 18) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "User must be at least 18 years old.");
            }
        }

        return userRepository.findById(id).map(existing -> {
            // If email provided and changed, check uniqueness
            if (dto.getEmail() != null && !dto.getEmail().equals(existing.getEmail())) {
                if (userRepository.existsByEmail(dto.getEmail())) {
                    throw new org.springframework.web.server.ResponseStatusException(
                            org.springframework.http.HttpStatus.BAD_REQUEST,
                            "Email is already registered.");
                }
            }
            if (dto.getName() != null)
                existing.setName(dto.getName());
            if (dto.getSurname() != null)
                existing.setSurname(dto.getSurname());
            if (dto.getProphilePhoto() != null)
                existing.setProphilePhoto(dto.getProphilePhoto());
            if (dto.getEmail() != null)
                existing.setEmail(dto.getEmail());
            if (dto.getPassword() != null)
                existing.setPassword(passwordEncoder.encode(dto.getPassword())); // TODO: encrypt
            if (dto.getBirthDate() != null)
                existing.setBirthDate(dto.getBirthDate());
            if (dto.getRole() != null)
                existing.setRole(dto.getRole());
            if (dto.getVerification() != null)
                existing.setVerification(dto.getVerification());

            User updated = userRepository.save(existing);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
    }

    private UserResponseDTO mapToResponse(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setUserId(user.getUserId());
        dto.setName(user.getName());
        dto.setSurname(user.getSurname());
        dto.setProphilePhoto(user.getProphilePhoto());
        dto.setEmail(user.getEmail());
        dto.setBirthDate(user.getBirthDate());
        dto.setRole(user.getRole());
        dto.setVerification(user.getVerification());
        return dto;
    }
}