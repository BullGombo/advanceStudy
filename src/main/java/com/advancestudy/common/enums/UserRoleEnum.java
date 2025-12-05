package com.advancestudy.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserRoleEnum {
    // ROLE_ 을 반드시 붙여서 써야함
    // SecurityContextHolderAwareRequestFilter에서 확인가능
    // rolePrefix가 "ROLE_"
    // SecurityContextHolder에 값을 넘겨줄 때, 제대로 인가작업이 진행되려면 맞춰야함
    ADMIN("ROLE_ADMIN", "관리자 권한"),
    NORMAL("ROLE_NORMAL", "일반 사용자 권한")
    ;

    private final String role;  // Spring Security에서 사용하는 권한 이름 정의
    private final String description;

}
