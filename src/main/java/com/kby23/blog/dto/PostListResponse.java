package com.kby23.blog.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PostListResponse {
    private Long id;
    private String title;
    private String author;
    private Boolean commentEnabled;
}
