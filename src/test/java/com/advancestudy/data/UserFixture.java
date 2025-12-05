package com.advancestudy.data;

import com.advancestudy.common.entity.User;
import com.advancestudy.common.enums.UserRoleEnum;

public class UserFixture {

    public static String DEFAULT_USERNAME = "김동욱기본데이터";
    public static String DEFAULT_PASSWORD = "1234";
    public static String DEFAULT_EMAIL = "test@naver.com";

    public static User createUserAdminRole(){
        return new User(DEFAULT_USERNAME, DEFAULT_PASSWORD, DEFAULT_EMAIL, UserRoleEnum.ADMIN);
    }

    public static User createUserNormalRole(){
        return new User(DEFAULT_USERNAME, DEFAULT_PASSWORD, DEFAULT_EMAIL, UserRoleEnum.NORMAL);
    }

}
