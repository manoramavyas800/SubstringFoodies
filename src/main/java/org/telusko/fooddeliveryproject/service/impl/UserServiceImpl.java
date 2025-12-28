package org.telusko.fooddeliveryproject.service.impl;


import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.telusko.fooddeliveryproject.dto.UserDto;
import org.telusko.fooddeliveryproject.model.User;
import org.telusko.fooddeliveryproject.repository.UserRepository;
import org.telusko.fooddeliveryproject.service.UserService;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    private ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public UserDto saveUser(UserDto user) {
        User savedUser = userRepository.save(modelMapper.map(user, User.class));
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto updateUser(UserDto user, String userId) {
        return null;
    }

    @Override
    public void deleteUser(String userId) {

    }

    @Override
    public UserDto getUser(String userId) {
        return null;
    }

    @Override
    public UserDto getUserByEmail(String email) {
        return null;
    }

    @Override
    public List<UserDto> getUsers() {
        return List.of();
    }

    @Override
    public List<UserDto> searchUserName(String keyword) {
        return List.of();
    }
}
