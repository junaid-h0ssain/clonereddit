package com.junu.clonereddit.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Request DTO for updating an existing post.
 */
@Data
public class PostUpdateRequest {

    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    private String title;

    @Size(min = 1, max = 10000, message = "Content must be between 1 and 10000 characters")
    private String contents;
}
