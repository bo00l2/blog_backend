package com.kby23.blog.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
    @Column(nullable = false)
    private String content;

    private Boolean commentEnabled = true;

    public void update(String title, String content, Boolean commentEnabled) {
        if (title != null) {
            this.title = title;
        }
        if (content != null) {
            this.content = content;
        }
        if (commentEnabled != null) {
            this.commentEnabled = commentEnabled;
        }
    }
}
