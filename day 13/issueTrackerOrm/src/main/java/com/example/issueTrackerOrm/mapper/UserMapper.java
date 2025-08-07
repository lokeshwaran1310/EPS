package com.example.issueTrackerOrm.mapper;

import com.example.issueTrackerOrm.domain.User;
import com.example.issueTrackerOrm.dto.UserRequestDto;
import com.example.issueTrackerOrm.dto.UserResponseDto;

public class UserMapper {
    public static User toUserEntity(UserRequestDto userdto){
        User user = new User();
        user.setName(userdto.getName());
        user.setRole(userdto.getRole());
        return user;     
    }
    public static UserResponseDto toUSerResponseDto(User user){
        UserResponseDto userresponse=new UserResponseDto();
        userresponse.setId(user.getId());
        userresponse.setName(user.getName());
        userresponse.setRole(user.getRole());
        return userresponse;
    }
}
