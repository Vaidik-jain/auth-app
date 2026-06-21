package com.projects.auth_app.services.impl;

import com.projects.auth_app.dtos.UserDto;
import com.projects.auth_app.entities.User;
import com.projects.auth_app.exceptions.UserAlreadyExistsException;
import com.projects.auth_app.exceptions.UsersNotFoundException;
import com.projects.auth_app.helper.UserHelper;
import com.projects.auth_app.repositories.UserRepository;
import com.projects.auth_app.services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceimpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = modelMapper.map(userDto, User.class);
        if (userDto.getEmail() == null || userDto.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Enter valid email");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException(user.getEmail());
        }

//        User user= modelMapper.map(userDto,User.class);
        User savedUser = userRepository.save(user);

        return modelMapper.map(savedUser, UserDto.class);

    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsersNotFoundException("User Not Found by given "+email));

        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {
        UUID uuid = UserHelper.parseUUID(userId);
        User ExistingUser= userRepository.findById(uuid).orElseThrow(()->
                new UsersNotFoundException("User Not Exist "+uuid));
       if(userDto.getName() !=null) ExistingUser.setName(userDto.getName());
       User updtedUser= userRepository.save(ExistingUser);
        return modelMapper.map(updtedUser,UserDto.class);
    }

    @Override
    public void deleteUser(String userId) {

        UUID uuid = UserHelper.parseUUID(userId);

        if (!userRepository.existsById(uuid)) {
            throw new UsersNotFoundException("User not found with id: " + userId);
        }

        userRepository.deleteById(uuid);
    }

    @Override
    public UserDto getUserById(String userId) {
        UUID uuid = UserHelper.parseUUID(userId);;

        try {
            uuid = UUID.fromString(userId);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID: " + userId);
        }

        User user = userRepository.findById(uuid)
                .orElseThrow(() -> new UsersNotFoundException("User not found with given "+userId));

        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public Iterable<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            throw new UsersNotFoundException(

                    "No users found"
            );
        }
        return users
                .stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();
    }
}
