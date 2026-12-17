package com.example.southmartbackend.dto;

public record UserResponse(Integer id, String username, String email, String firstName, String lastName) {
    public static UserResponse from(com.example.southmartbackend.model.User user) {
        return new UserResponse(
                user.getUserID(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName()
        );
    }
}
