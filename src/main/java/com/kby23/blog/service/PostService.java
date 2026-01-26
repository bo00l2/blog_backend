package com.kby23.blog.service;

import com.kby23.blog.dto.PostDetailResponse;
import com.kby23.blog.dto.PostListResponse;
import com.kby23.blog.dto.PostRequest;
import com.kby23.blog.dto.PostUpdateRequest;
import com.kby23.blog.entity.Post;
import com.kby23.blog.entity.User;
import com.kby23.blog.exception.ForbiddenException;
import com.kby23.blog.exception.PostNotFoundException;
import com.kby23.blog.repository.PostRepository;
import com.kby23.blog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public void create(PostRequest req, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("유저 없음"));

        Post post = Post.builder()
                .title(req.getTitle())
                .content(req.getContent())
                .author(user) // author에 User 엔티티 연결
                .build();

        postRepository.save(post);
    }

    // 게시물 목록 조회
    public List<PostListResponse> getPosts() {
        return postRepository.findAll()
                .stream()
                .map(post -> new PostListResponse(
                        post.getId(),
                        post.getTitle(),
                        post.getAuthor().getNickname(),
                        post.getCommentEnabled()
                )).toList();
    }

    // 게시물 단건 조회
    public PostDetailResponse getPost(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(PostNotFoundException::new);

        return new PostDetailResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor().getNickname(),
                post.getCommentEnabled()
        );
    }

    // 게시글 수정
    @Transactional
    public void updatePost(Long postId, User loginUser, PostUpdateRequest req) {

        Post post = postRepository.findById(postId)
                .orElseThrow(PostNotFoundException::new);

        validateAuthor(post, loginUser);

        post.update(
                req.getTitle(),
                req.getContent(),
                req.getCommentEnabled()
        );
    }

    // 게시글 삭제
    @Transactional
    public void deletePost(Long postId, User loginUser) {
        Post post = postRepository.findById(postId)
                .orElseThrow(PostNotFoundException::new);

        validateAuthor(post, loginUser);

        postRepository.delete(post);
    }

    // 작성자 검증 (수정 / 삭제 공통 로직)
    private void validateAuthor(Post post, User loginUser) {
        if (!post.getAuthor().getId().equals(loginUser.getId())) {
            throw new ForbiddenException();
        }
    }

}
