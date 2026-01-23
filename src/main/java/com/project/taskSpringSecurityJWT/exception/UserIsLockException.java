package com.project.taskSpringSecurityJWT.exception;

public class UserIsLockException extends RuntimeException {
    public UserIsLockException(String message) {
        super(message);
    }
}
