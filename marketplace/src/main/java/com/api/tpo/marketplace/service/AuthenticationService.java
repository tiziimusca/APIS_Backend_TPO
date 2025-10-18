package com.api.tpo.marketplace.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.controllers.auth.AuthenticationRequest;
import com.api.tpo.marketplace.controllers.auth.AuthenticationResponse;
import com.api.tpo.marketplace.controllers.auth.RegisterRequest;
import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
        private final UserRepository repository;
        private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;
        private final AuthenticationManager authenticationManager;

        public AuthenticationResponse register(RegisterRequest request) {
                var user = User.builder()
                                .name(request.getName())
                                .surname(request.getSurname())
                                .prophilePhoto(request.getProphilePhoto())
                                .email(request.getEmail())
                                .password(passwordEncoder.encode(request.getPassword()))
                                .birthDate(request.getBirthDate())
                                .role(request.getRole())
                                .verification(request.getVerification())
                                .build();
                if (repository.existsByEmail(request.getEmail())) {
                        throw new org.springframework.web.server.ResponseStatusException(
                                        org.springframework.http.HttpStatus.BAD_REQUEST,
                                        "Email is already registered.");
                }
                repository.save(user);
                var jwtToken = jwtService.generateToken(user);
                return AuthenticationResponse.builder()
                                .accessToken(jwtToken)
                                .build();
        }

        public AuthenticationResponse authenticate(AuthenticationRequest request) {
                authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                                request.getEmail(),
                                                request.getPassword()));

                var user = repository.findByEmail(request.getEmail())
                                .orElseThrow();
                var jwtToken = jwtService.generateToken(user);

                return AuthenticationResponse.builder()
                                .accessToken(jwtToken)
                                .image(user.getProphilePhoto())
                                .build();
        }
}
