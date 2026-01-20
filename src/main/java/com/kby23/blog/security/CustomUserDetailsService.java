package com.kby23.blog.security;

import com.kby23.blog.entity.User;
import com.kby23.blog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
// 인증 인프라
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // Spring Security가 로그인 시 자동으로 호출하는 메서드
    // @param email 로그인 요청 시 입력한 username (여기서는 email)

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // 1. DB에서 사용자 조회
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("존재하지 않는 사용자"));

        // 2. User -> UserPrincipal로 변환해서 반환
        return new CustomUserDetails(user);
    }
}
