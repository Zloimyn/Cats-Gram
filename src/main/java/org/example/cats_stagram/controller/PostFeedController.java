package org.example.cats_stagram.controller;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.cats_stagram.execptions.IncorrectParameterException;
import org.example.cats_stagram.models.Post;
import org.example.cats_stagram.services.PostService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import static org.example.cats_stagram.utils.Constants.SORTS;

@RestController
@RequiredArgsConstructor
public class PostFeedController {

    private final PostService postService;

    @PostMapping("/feed/friends")
    List<Post> getFriendsFeed(@RequestBody FeedParams feedParams) {
        if (feedParams == null || feedParams.getFriendsEmails().isEmpty()) {
            throw new IncorrectParameterException("Неверно заполнены параметры");
        }
        if (!SORTS.contains(feedParams.sort)){
            throw new IncorrectParameterException("sort");
        }
        if (feedParams.size <= 0) {
            throw new IncorrectParameterException("size");
        }
        if (feedParams.page < 0){
            throw new IncorrectParameterException("page");
        }

        List<Post> result = new ArrayList<>();
        for (String friend : feedParams.friendsEmails) {
            result.addAll(postService.findPostsByUser(friend));
        }
        return result;
    }

    @Setter
    @Getter
    private static class FeedParams {
        private Integer page;
        private String sort;
        private Integer size;
        private List<String> friendsEmails;
    }
}