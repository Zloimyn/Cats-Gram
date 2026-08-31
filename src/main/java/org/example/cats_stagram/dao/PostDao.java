package org.example.cats_stagram.dao;

import org.example.cats_stagram.models.Post;
import org.example.cats_stagram.models.User;

import java.util.Collection;

public interface PostDao {
    Collection<Post> findPostsByUser(User user);
}