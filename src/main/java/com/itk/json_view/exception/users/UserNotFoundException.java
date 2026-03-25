package com.itk.json_view.exception.users;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(long id) {
        super(String.format("User with id %s is not found", id));
    }
}
