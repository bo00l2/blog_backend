package com.kby23.blog.controller;

import com.kby23.blog.dto.PostDetailResponse;
import com.kby23.blog.dto.PostListResponse;
import com.kby23.blog.dto.PostRequest;
import com.kby23.blog.dto.PostUpdateRequest;
import com.kby23.blog.security.CustomUserDetails;
import com.kby23.blog.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping
    public List<PostListResponse> getPosts() {
        return postService.getPosts();
    }

    // 게시글 조회
    @GetMapping("/{postId}")
    public PostDetailResponse getPost(@PathVariable Long postId){
        return postService.getPost(postId);
    }

    // 수정
    @PutMapping("/{postId}")
    public void update(
            @PathVariable Long postId,
            @RequestBody PostUpdateRequest req,
            @AuthenticationPrincipal CustomUserDetails user
            ) {
        postService.updatePost(postId, user.getId(), req);
    }

    // 삭제
    @DeleteMapping("/{postId}")
    public void delete(
            @PathVariable Long postId,
            @AuthenticationPrincipal CustomUserDetails user
    ) {
        postService.deletePost(postId, user.getId());
    }

}
