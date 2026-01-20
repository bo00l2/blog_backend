package com.kby23.blog.controller;

import com.kby23.blog.dto.PostRequest;
import com.kby23.blog.security.CustomUserDetails;
import com.kby23.blog.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    @PostMapping
    public void create(
            @RequestBody PostRequest req,
            @AuthenticationPrincipal CustomUserDetails userDetails
            ) {
        postService.create(req, userDetails.getUser().getId());
    }

}
