package com.advancestudy.domain.user.service;

import com.advancestudy.common.entity.User;
import com.advancestudy.common.utils.JWTUtil;
import com.advancestudy.domain.user.model.dto.UserDto;
import com.advancestudy.domain.user.model.request.LoginRequest;
import com.advancestudy.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTUtil jwtUtil;

    @Transactional
    public User save(User user) {
        return userRepository.save(user);
    }

    @Transactional
    public String login(LoginRequest request) {

        // 요청dto에서 유저명과 비밀번호 추출
        String username = request.getUsername();
        String rawPassword = request.getPassword();

        // 레포지토리에 해당 유저 검색, 없을 시 예외처리
        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new IllegalStateException("Username : " + username + " 존재하지 않음")
        );

        // 해당 유저의 비밀번호 대조, 일치하지 않을 경우 예외처리
        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new IllegalStateException("비밀번호 불일치");
        }

        // 위의 조건문 모두 통과 시, 토큰 발행
        return jwtUtil.generateToken(user.getUsername(), user.getRoleEnum());

    }

    @Transactional
    public void updateUserEmail(String username, String email) {

        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new IllegalStateException("Username : " + username)
        );

        user.updateEmail(email);

        userRepository.save(user);

        log.info(" ----- 5번째 : Service레이어 메서드 : Controller에서 호출한 메서드 수행");
    }

    @Transactional
    public UserDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new IllegalStateException("등록된 사용자가 없습니다.")
        );
        return UserDto.from(user);
    }

    @Transactional
    public UserDto updateUserEmailByJpql(String username, String email) {

        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new IllegalStateException("없는 사용자")
        );

        userRepository.updateUserEmailByJpql(username, email);

        user.updateEmail(email);

        return UserDto.from(user);
    }

    @Transactional
    public void deleteUserByJpql(String username) {
        userRepository.deleteUserByJpql(username);
    }

}
