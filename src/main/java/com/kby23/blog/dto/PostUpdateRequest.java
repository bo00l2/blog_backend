package com.kby23.blog.dto;

import lombok.Getter;

@Getter
public class PostUpdateRequest {
    private String title;
    private String content;
    private Boolean commentEnabled;
}
