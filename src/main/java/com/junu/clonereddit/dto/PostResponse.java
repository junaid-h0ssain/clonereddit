package com.junu.clonereddit.dto;

import com.junu.clonereddit.model.Post;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Response DTO for post data.
 */
@Data
@AllArgsConstructor
public class PostResponse {
    private Long id;
    private String title;
    private String contents;
    private Long userId;
    private String userName;
    private LocalDateTime createdAt;

    public static PostResponse fromPost(Post post) {
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContents(),
                post.getUser().getId(),
                post.getUser().getName(),
                post.getCreatedAt()
        );
    }
}
