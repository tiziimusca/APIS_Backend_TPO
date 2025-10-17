package com.api.tpo.marketplace.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.dto.UserRequestDTO;
import com.api.tpo.marketplace.entity.dto.UserResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.PatchMapping;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO dto) {
        UserResponseDTO created = userService.createUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!userIdFromToken.equals(id) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        UserResponseDTO dto = userService.getUserById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> getAllUsers(Pageable pageable,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        Page<UserResponseDTO> dtos = userService.getAllUsers(pageable);
        return ResponseEntity.ok(dtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDTO dto,
            @RequestHeader("Authorization") String token) {
        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!userIdFromToken.equals(id) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        UserResponseDTO updated = userService.updateUser(id, dto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDTO> patchUser(
            @PathVariable Long id,
            @RequestBody UserRequestDTO dto,
            @RequestHeader("Authorization") String token) {
        // Reuse same auth rules and service logic as PUT; service handles partial updates
        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!userIdFromToken.equals(id) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        UserResponseDTO updated = userService.updateUser(id, dto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!userIdFromToken.equals(id) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
