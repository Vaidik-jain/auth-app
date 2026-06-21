package com.projects.auth_app.controller;

import com.projects.auth_app.dtos.UserDto;
import com.projects.auth_app.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("/auth/user")
@RestController
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userDto));
    }

    @GetMapping
    public ResponseEntity<Iterable<UserDto>> getAllUsers() {
        Iterable<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto> getUserByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                userService.getUserByEmail(email));
    }

    @GetMapping("/id/{Id}")
    public ResponseEntity<UserDto> getUserById(
            @PathVariable String Id
    ) {
        return ResponseEntity.ok(userService.getUserById(Id));
    }

    @DeleteMapping("/delete/{Id}")
    public void deleteUser(@PathVariable String Id) {
        userService.deleteUser(Id);
    }

    @PutMapping("/update/{Id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto,@PathVariable String Id){
        return ResponseEntity.ok(userService.updateUser(userDto,Id));
    }
}
