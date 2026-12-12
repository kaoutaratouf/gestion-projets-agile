package com.example.GestiondeProjetsAgile.service;

import com.example.GestiondeProjetsAgile.dto.request.UserRequest;
import com.example.GestiondeProjetsAgile.dto.request.UserUpdateRequest;
import com.example.GestiondeProjetsAgile.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    List<UserResponse> findAll();

    UserResponse findById(Long id);

    UserResponse create(UserRequest request);

    UserResponse update(Long id, UserUpdateRequest request);

    void delete(Long id);
}