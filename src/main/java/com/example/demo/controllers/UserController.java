package com.example.demo.controllers;

import com.example.demo.dtos.UserDto;
import com.example.demo.models.User;
import com.example.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users")
    public List<UserDto> getUsers(){
        UserRepository userRepository = new UserRepository();
        return userRepository.getUsers().stream()
                .map(user -> new UserDto(user.getName(),user.getEmail())).toList();
    }
    @GetMapping("/users/{id}")
    public UserDto getUserById(@PathVariable String id) {
        return userRepository.getUsers().stream()
                .filter(user -> user.getId().equals(id))
                .map(user -> new UserDto(user.getName(), user.getEmail()))
                .findFirst()
                .orElse(null);
    }

    @PostMapping("/users")
    public String createUser(@RequestBody UserDto userDto){
        userRepository.addUser(new User(userDto.getName(), userDto.getEmail()));
        return "User create successfully";
    }

    @PutMapping("/users/{id}")
    public String updateUser(@PathVariable String id, @RequestBody UserDto userDto){
        User updateUser = new User(id,userDto.getName(),userDto.getEmail());
        userRepository.editUser(updateUser);
        return "User update successfully";
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable String id) {
        User userToDelete = userRepository.getUsers().stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (userToDelete != null) {
            userRepository.removeUser(userToDelete);
            return "User deleted successfully";
        }
        return "User not found";
    }
}
