package com.junu.clonereddit.exception;

/**
 * Thrown when a requested post is not found.
 */
public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(Long id) {
        super("Post not found with id: " + id);
    }
}
