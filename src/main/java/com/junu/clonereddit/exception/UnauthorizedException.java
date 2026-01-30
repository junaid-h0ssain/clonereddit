package com.junu.clonereddit.exception;

/**
 * Thrown when a user tries to perform an action they're not authorized for.
 */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
