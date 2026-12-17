package com.example.southmartbackend.service;

import com.example.southmartbackend.dto.RegisterRequest;
import com.example.southmartbackend.dto.UserResponse;
import com.example.southmartbackend.model.User;
import com.example.southmartbackend.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Ref;
import java.util.Locale;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    @Transactional
    public UserResponse registerUser(RegisterRequest request) {
        String email = request.email().toLowerCase(Locale.ROOT);
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }
        User user = userRepository.save(new User(request.username(), email, encoder.encode(request.password())));
        return new UserResponse(user.getUserID(), user.getUsername(), user.getEmail(), user.getFirstName(), user.getLastName());
    }
}
