package com.projects.auth_app.services;

import com.projects.auth_app.dtos.UserDto;

public interface AuthService {

    UserDto registerUser(UserDto userDto);
}
