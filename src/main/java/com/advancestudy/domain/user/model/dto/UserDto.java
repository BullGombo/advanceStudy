package com.advancestudy.domain.user.model.dto;

import com.advancestudy.common.entity.User;
import com.advancestudy.common.enums.UserRoleEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long id;
    private String username;
    private String email;
    private UserRoleEnum roleEnum;

    public static UserDto from(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getRoleEnum());
    }

}
