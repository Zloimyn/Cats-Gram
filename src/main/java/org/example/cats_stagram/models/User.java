package org.example.cats_stagram.models;

import lombok.*;

import java.time.LocalDate;
import java.util.Objects;

@Setter
@Getter
@EqualsAndHashCode
public class User {
    private String username;
    private String email;
    private String nickname;
    private LocalDate birthdate;

    public User(String email,String username, String nickname) {
        this.email = email;
        this.username = username;
        this.nickname = nickname;
    }
}