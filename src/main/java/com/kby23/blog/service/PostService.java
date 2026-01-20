package com.kby23.blog.service;

import com.kby23.blog.dto.PostRequest;
import com.kby23.blog.entity.Post;
import com.kby23.blog.entity.User;
import com.kby23.blog.repository.PostRepository;
import com.kby23.blog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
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
}
