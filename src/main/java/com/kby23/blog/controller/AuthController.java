package com.kby23.blog.controller;

import com.kby23.blog.dto.LoginRequest;
import com.kby23.blog.dto.SignupRequest;
import com.kby23.blog.entity.User;
import com.kby23.blog.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    // 회원가입
    @PostMapping("/signup")
    public void signup(@RequestBody SignupRequest req) {
        // 나중에 중복 이메일 검증 추가 가능
        User user = User.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .nickname(req.getNickname())
                .build();

        userRepository.save(user);
    }

    // 로그인
    @PostMapping("/login")
    public void login(@RequestBody LoginRequest req, HttpServletRequest request) {

        // 실제 인증은 Spring Security가 처리
        // 성공하면 SecurityContext에 UserPrincipal 저장됨

        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(
                        req.getEmail(),
                        req.getPassword()
                );

        // 1. 인증 수행 (CustomUserDetailsService가 호출됨)
        Authentication auth =
                authenticationManager.authenticate(token);

        // 2. SecurityContext 생성 + 인증 정보 저장
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);

        // 3. 세션에 SecurityContext 저장!!
        request.getSession(true).setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                context
        );
    }


}
