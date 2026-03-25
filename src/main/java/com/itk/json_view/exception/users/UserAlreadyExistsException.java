package com.itk.json_view.exception.users;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String email) {
        super(String.format("User with email %s is already exists", email));
    }
}
