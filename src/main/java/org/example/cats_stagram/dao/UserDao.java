package org.example.cats_stagram.dao;

import org.example.cats_stagram.models.User;

import java.util.Optional;

public interface UserDao {
    Optional<User> findUserById(String id);
}
