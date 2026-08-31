package org.example.cats_stagram.controller;

import org.example.cats_stagram.models.Post;
import org.example.cats_stagram.services.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class PostController {
    private final PostService postService;
    public PostController(PostService postService) {
        this.postService = postService;
    }
    @GetMapping("/posts")
    public Collection<Post> findAll(@RequestParam String userId) {
        return postService.findPostsByUser(userId);
    }
}
