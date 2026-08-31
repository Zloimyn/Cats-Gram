package org.example.cats_stagram.services;

import lombok.RequiredArgsConstructor;
import org.example.cats_stagram.dao.UserDao;
import org.example.cats_stagram.models.User;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserDao userDao;
    public Optional<User> findUserById(String id) {
        return userDao.findUserById(id);
    }
}
