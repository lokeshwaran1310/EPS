package com.example.issueTrackerOrm.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.issueTrackerOrm.domain.User;
import com.example.issueTrackerOrm.dto.UserRequestDto;
import com.example.issueTrackerOrm.dto.UserResponseDto;
import com.example.issueTrackerOrm.exception.DuplicateResourceException;
import com.example.issueTrackerOrm.exception.InvalidRequestException;
import com.example.issueTrackerOrm.exception.ResourceNotFoundException;
import com.example.issueTrackerOrm.mapper.UserMapper;
import com.example.issueTrackerOrm.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;
   @Override
    public UserResponseDto createUser(UserRequestDto userRequest) {
        User existingUser = userRepository.findByname(userRequest.getName());
        if(existingUser != null){
            throw new DuplicateResourceException("User with name '" + userRequest.getName() + "' already exists");
        }
        
        User user = UserMapper.toUserEntity(userRequest);
        User savedUser = userRepository.save(user);
        return UserMapper.toUSerResponseDto(savedUser);
    }

    @Override
    public UserResponseDto findByUsername(String username) {
        if(username == null || username.trim().isEmpty()){
            throw new InvalidRequestException("Username cannot be null or empty");
        }
        User user = userRepository.findByname(username);
        if(user == null){
            throw new ResourceNotFoundException("User with username '" + username + "' not found");
        }
        return UserMapper.toUSerResponseDto(user);
    }

    @Override
    public UserResponseDto findByUserId(long userId) {
        if(userId <= 0){
            throw new InvalidRequestException("User ID must be a positive number");
        }
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User with ID " + userId + " not found"));
        return UserMapper.toUSerResponseDto(user);
    }

    @Override
    public void deleteByUserId(long userId) {
        if(userId <= 0){
            throw new InvalidRequestException("User ID must be a positive number");
        }
        User user = userRepository.findById(userId).orElse(null);
        if(user == null){
            throw new ResourceNotFoundException("User with ID " + userId + " not found");
        }
        userRepository.deleteById(userId);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto userRequest) {
        if(id == null || id <= 0){
            throw new InvalidRequestException("User ID must be a positive number");
        }
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser == null) {
            throw new ResourceNotFoundException("User with ID " + id + " not found");
        }
    
        if(!existingUser.getName().equals(userRequest.getName())){
            User duplicateUser = userRepository.findByname(userRequest.getName());
            if(duplicateUser != null){
                throw new DuplicateResourceException("User with name '" + userRequest.getName() + "' already exists");
            }
        }
        
        existingUser.setName(userRequest.getName());
        existingUser.setRole(userRequest.getRole());
        User updatedUser = userRepository.save(existingUser);
        return UserMapper.toUSerResponseDto(updatedUser);
    }
    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        if(users.isEmpty()){
            throw new ResourceNotFoundException("No users found");
        }
        return users.stream()
                .map(UserMapper::toUSerResponseDto)
                .collect(Collectors.toList());
    }
    
}
