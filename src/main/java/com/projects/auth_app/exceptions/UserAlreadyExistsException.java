package com.projects.auth_app.exceptions;

public class UserAlreadyExistsException extends RuntimeException{
    public UserAlreadyExistsException(String email) {
        super("User already exists with email: " + email);
    }
}
