package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.request.UserRequest;
import com.example.GestiondeProjetsAgile.dto.request.UserUpdateRequest;
import com.example.GestiondeProjetsAgile.dto.response.UserResponse;
import com.example.GestiondeProjetsAgile.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .nom(user.getNom())
                .prenom(user.getPrenom())
                .email(user.getEmail())
                .build();
    }

    // Le mot de passe est déjà hashé par le service
    public User toEntity(UserRequest request, String encodedPassword) {
        return User.builder()
                .nom(request.nom())
                .prenom(request.prenom())
                .email(request.email())
                .motDePasse(encodedPassword)
                .build();
    }

    public void updateEntity(User user, UserUpdateRequest request) {
        user.setNom(request.nom());
        user.setPrenom(request.prenom());
        user.setEmail(request.email());
    }
}