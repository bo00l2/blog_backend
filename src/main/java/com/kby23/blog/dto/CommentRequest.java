package com.kby23.blog.dto;

import lombok.Getter;

@Getter
public class CommentRequest {
    // 댓글 내용
    private String content;

    // null이면 댓글, 값 있으면 대댓글
    private Long parentId;
}
