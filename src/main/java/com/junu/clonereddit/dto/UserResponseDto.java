package com.junu.clonereddit.dto;

import com.junu.clonereddit.model.Role;
import com.junu.clonereddit.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Response DTO for user data (excludes password).
 */
@Data
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String profession;
    private Role role;

    public static UserResponseDto fromUser(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getProfession(),
                user.getRole()
        );
    }
}
