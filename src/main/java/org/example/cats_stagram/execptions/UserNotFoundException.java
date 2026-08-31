package org.example.cats_stagram.execptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String email){
        throw new RuntimeException("Пользователь с такой почты не найден: " + email);
    }
}
