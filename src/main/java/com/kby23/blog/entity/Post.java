package com.kby23.blog.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 게시글 작성자(여러 개의 게시글 작성 가능)
    @ManyToOne(fetch = FetchType.LAZY)
    private User author;

    @Column(nullable = false)
    private String title;

    // 게시글 본문 (길 수 있으므로 LOB)
    @Lob
    private String content;

    private boolean commentEnabled = true;
}
