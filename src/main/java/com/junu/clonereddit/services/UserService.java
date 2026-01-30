package com.junu.clonereddit.services;

import com.junu.clonereddit.dto.UserRegistrationRequest;
import com.junu.clonereddit.dto.UserResponseDto;
import com.junu.clonereddit.exception.DuplicateEmailException;
import com.junu.clonereddit.exception.UserNotFoundException;
import com.junu.clonereddit.model.Role;
import com.junu.clonereddit.model.User;
import com.junu.clonereddit.model.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Register a new user with validation.
     */
    public UserResponseDto registerUser(UserRegistrationRequest request) {
        // Check for duplicate email
        if (userRepo.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(request.getEmail());
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setProfession(request.getProfession());
        user.setRole(Role.USER); // Default role

        User savedUser = userRepo.save(user);
        return UserResponseDto.fromUser(savedUser);
    }

    /**
     * Get user by ID.
     */
    public UserResponseDto getUserById(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return UserResponseDto.fromUser(user);
    }

    /**
     * Get user by email.
     */
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }
}
