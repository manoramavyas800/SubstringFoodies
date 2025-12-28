package org.telusko.fooddeliveryproject.service;

import org.telusko.fooddeliveryproject.dto.OrderDto;
import org.telusko.fooddeliveryproject.dto.OrderPlaceRequest;
import org.telusko.fooddeliveryproject.dto.UserDto;

public interface AuthService {

    UserDto registerUser(UserDto userDto);

}
