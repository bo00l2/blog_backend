package com.kby23.blog.service;

import com.kby23.blog.entity.Comment;
import com.kby23.blog.entity.Post;
import com.kby23.blog.entity.User;
import com.kby23.blog.repository.CommentRepository;
import com.kby23.blog.repository.PostRepository;
import com.kby23.blog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    // 댓글 / 대댓글 생성
    public Long createComment(Long postId, Long userId, String content, Long parentId) {

        // 게시글 존재 확인
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("게시글 없음"));

        // 댓글 비활성화 체크
        if (!post.getCommentEnabled()) {
            throw new IllegalStateException("댓글이 비활성화된 게시글");
        }

        // 작성자 확인
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("유저 없음"));

        Comment parent = null;

        // 대댓글인 경우
        if (parentId != null) {
            parent = commentRepository.findById(parentId)
                    .orElseThrow(() -> new IllegalArgumentException("부모 댓글 없음"));

            // 대댓글 깊이 제한 (2단계 방지 - 트리 무한 확장 방지)
            if(parent.getParent() != null) {
                throw new IllegalArgumentException("대댓글은 1단계까지만 허용");
            }

            // 다른 게시글 댓글에 달리는 것 방지 (IDOR)
            if(!parent.getPost().getId().equals(postId)) {
                throw new IllegalArgumentException("잘못된 접근");
            }
        }

        Comment comment = Comment.create(post, user, parent, content);
        commentRepository.save(comment);

        return comment.getId();
    }

    // 댓글 삭제
    public void deleteComment(Long commentId, Long userId) {

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("댓글 없음"));

        // 작성자 or 게시글 작성자만 삭제 가능
        if (!comment.getAuthor().getId().equals(userId)
            && !comment.getPost().getAuthor().getId().equals(userId)) {
            throw new SecurityException("삭제 권한 없음");
        }

        comment.delete();
    }

}
