package com.example.issueTrackerOrm.service;

import java.util.List;

import com.example.issueTrackerOrm.dto.UserRequestDto;
import com.example.issueTrackerOrm.dto.UserResponseDto;

public interface UserService {

    UserResponseDto createUser(UserRequestDto userRequest);
    UserResponseDto findByUsername(String username);
    UserResponseDto findByUserId(long userId);
    void deleteByUserId(long userId);
    UserResponseDto updateUser(Long id, UserRequestDto userRequest);
    List<UserResponseDto> getAllUsers(); 
    
}
