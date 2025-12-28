package org.telusko.fooddeliveryproject.service;


import org.telusko.fooddeliveryproject.dto.UserDto;
import org.telusko.fooddeliveryproject.model.User;

import java.util.List;

public interface UserService {

    UserDto saveUser(UserDto user);
    UserDto updateUser(UserDto user, String userId);

    void deleteUser(String userId);
    UserDto getUser(String userId);
    UserDto getUserByEmail(String email);
    List<UserDto> getUsers();
    List<UserDto> searchUserName(String keyword);


}