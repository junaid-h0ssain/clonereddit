package com.junu.clonereddit.services;

import com.junu.clonereddit.dto.ApiResponse;
import com.junu.clonereddit.dto.PostResponse;
import com.junu.clonereddit.dto.UserRegistrationRequest;
import com.junu.clonereddit.dto.UserResponseDto;
import com.junu.clonereddit.model.User;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;
    private final PostService postService;

    public UserController(UserService userService, PostService postService) {
        this.userService = userService;
        this.postService = postService;
    }

    /**
     * Register a new user (public endpoint).
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDto>> registerUser(
            @Valid @RequestBody UserRegistrationRequest request) {
        UserResponseDto user = userService.registerUser(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully", user));
    }

    /**
     * Get the current authenticated user's profile.
     */
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponseDto>> getCurrentUser(
            @AuthenticationPrincipal User currentUser) {
        UserResponseDto userDto = UserResponseDto.fromUser(currentUser);
        return ResponseEntity.ok(ApiResponse.success(userDto));
    }

    /**
     * Get a user's profile by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUserById(@PathVariable Long id) {
        UserResponseDto user = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.success(user));
    }

    /**
     * Get all posts by a specific user.
     */
    @GetMapping("/{id}/posts")
    public ResponseEntity<ApiResponse<Page<PostResponse>>> getUserPosts(
            @PathVariable Long id,
            Pageable pageable) {
        Page<PostResponse> posts = postService.getPostsByUserId(id, pageable);
        return ResponseEntity.ok(ApiResponse.success(posts));
    }
}
