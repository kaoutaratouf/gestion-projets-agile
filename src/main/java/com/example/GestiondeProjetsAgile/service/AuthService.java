package com.example.GestiondeProjetsAgile.service;

import com.example.GestiondeProjetsAgile.dto.request.LoginRequest;
import com.example.GestiondeProjetsAgile.dto.request.UserRequest;
import com.example.GestiondeProjetsAgile.dto.response.AuthResponse;
import com.example.GestiondeProjetsAgile.dto.response.UserResponse;

public interface AuthService {

    AuthResponse register(UserRequest request);

    AuthResponse login(LoginRequest request);

    UserResponse getCurrentUser(String email);
}
