package org.example.cats_stagram.services;

import org.example.cats_stagram.dao.PostDao;
import org.example.cats_stagram.execptions.UserNotFoundException;
import org.example.cats_stagram.models.Post;
import org.example.cats_stagram.models.User;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class PostService {
    private final PostDao postDao;
    private final UserService userService;
    public PostService(PostDao postDao, UserService userService) {
        this.postDao = postDao;
        this.userService = userService;
    }
    public Collection<Post> findPostsByUser(String userId) {
        User user = userService.findUserById(userId)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с идентификатором " + userId + " не найден."));
        return postDao.findPostsByUser(user);
    }
}
