package com.projects.auth_app.controller;

import com.projects.auth_app.dtos.UserDto;
import com.projects.auth_app.services.AuthService;
import com.projects.auth_app.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/user/register")
public class authController {

    private final UserService userService;
    private final AuthService authService;

    @PostMapping()
    public ResponseEntity<UserDto> registeruser(@RequestBody UserDto userDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(userDto));
    }
}
