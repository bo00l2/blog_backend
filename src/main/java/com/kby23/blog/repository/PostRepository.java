package com.kby23.blog.repository;

import com.kby23.blog.entity.Post;
import com.kby23.blog.entity.User;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    // 특정 사용자의 게시글 목록 조회
    // 내 블로그 페이지용
    List<Post> findByAuthorOrderByIdDesc(User author);

    // 게시물 공개/비공개 기능 추가 시
    // 특정 사용자의 게시글 페이징 조회
    // 게시글 많아질 때 대비
//    Page<Post> findByAuthor(User author, Pageable pageable);
}
