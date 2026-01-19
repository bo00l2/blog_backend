package com.kby23.blog.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 어떤 게시글의 댓글인지
    @ManyToOne(fetch = FetchType.LAZY)
    private Post post;

    // 댓글 작성자
    @ManyToOne(fetch = FetchType.LAZY)
    private User author;

    // 부모 댓글 (null이면 일반 댓글, 있으면 대댓글)
    @ManyToOne(fetch = FetchType.LAZY)
    private Comment parent;

    // 대댓글 목록
    @OneToMany(mappedBy = "parent")
    private List<Comment> replies = new ArrayList<>();

    @Lob
    private String content;

    // soft delete 여부 (대댓글 깨짐 방지용)
    private boolean deleted = false;

    // 댓글 생성 팩토리 메서드
    public static Comment create(Post post, User author, Comment parent,String content) {
        Comment c = new Comment();
        c.post = post;
        c.author = author;
        c.parent = parent;
        c.content = content;
        return c;
    }

    // 댓글 삭제 처리
    // 실제 삭제 x / 대댓글 보호
    public void delete() {
        this.deleted = true;
        this.content = "삭제된 댓글입니다.";
    }

}
