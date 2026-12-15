package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.request.LoginRequest;
import com.example.GestiondeProjetsAgile.dto.request.UserRequest;
import com.example.GestiondeProjetsAgile.dto.response.AuthResponse;
import com.example.GestiondeProjetsAgile.dto.response.UserResponse;
import com.example.GestiondeProjetsAgile.exception.ResourceNotFoundException;
import com.example.GestiondeProjetsAgile.mapper.UserMapper;
import com.example.GestiondeProjetsAgile.repository.UserRepository;
import com.example.GestiondeProjetsAgile.security.JwtService;
import com.example.GestiondeProjetsAgile.service.AuthService;
import com.example.GestiondeProjetsAgile.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           JwtService jwtService,
                           UserService userService,
                           UserRepository userRepository,
                           UserMapper userMapper) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional
    public AuthResponse register(UserRequest request) {
        UserResponse user = userService.create(request); // checks email, hashes password
        return buildResponse(request.email(), user);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.motDePasse()));

        return buildResponse(request.email(), getCurrentUser(request.email()));
    }

    @Override
    public UserResponse getCurrentUser(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private AuthResponse buildResponse(String email, UserResponse user) {
        return new AuthResponse(
                jwtService.generateToken(email), "Bearer", jwtService.getExpirationMs(), user);
    }
}
