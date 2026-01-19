package com.kby23.blog.repository;

import com.kby23.blog.entity.Comment;
import com.kby23.blog.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    // 특정 게시글의 "최상위 댓글"만 조회
    // 모든 댓글 한 번에 조회하면 부모 + 자식 댓글이 섞이기 때문에
    // (대댓글은 Comment.replies로 접근)
    List<Comment> findByPostAndParentIsNullOrderByIdAsc(Post post);
}
