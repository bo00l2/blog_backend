package com.kby23.blog.controller;

import com.kby23.blog.dto.CommentRequest;
import com.kby23.blog.service.CommentService;
import com.kby23.blog.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts/{postId}/comments")
public class CommentController {

    private final CommentService commentService;

    // 댓글 / 대댓글 작성
    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable Long postId,
            @RequestBody CommentRequest req,
            @AuthenticationPrincipal UserPrincipal user) {
        commentService.createComment(
                postId,
                user.getId(),
                req.getContent(),
                req.getParentId()
        );

        return ResponseEntity.ok().build();
    }

    // 댓글 삭제
    @DeleteMapping("/{commentId}")
    public ResponseEntity<?> delete(
            @PathVariable Long commentId,
            @AuthenticationPrincipal UserPrincipal user) {

        commentService.deleteComment(commentId, user.getId());
        return ResponseEntity.ok().build();
    }

}
