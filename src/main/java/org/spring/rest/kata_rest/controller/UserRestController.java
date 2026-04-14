package org.spring.rest.kata_rest.controller;


import org.spring.rest.kata_rest.dto.UserDto;
import org.spring.rest.kata_rest.entity.Role;
import org.spring.rest.kata_rest.entity.User;
import org.spring.rest.kata_rest.services.UserServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class UserRestController {

    private final UserServices userServices;


    public UserRestController(UserServices userServices) {
        this.userServices = userServices;
    }

    @GetMapping("/admin/users")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        return ResponseEntity.ok(userServices.getAllUserDto());
    }

    @GetMapping("admin/users/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable int id) {
        return ResponseEntity.ok(userServices.getUserDto(id));
    }


    @PutMapping("/admin/users/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable int id, @RequestBody UserDto userDto) {
        UserDto updatedUser = userServices.updateUserFromDto(id, userDto);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("admin/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id) {
        userServices.removeUser(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/user")
    public ResponseEntity<UserDto> getCurrentUser(@AuthenticationPrincipal User user) {
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(userServices.getUserDto(user.getId()));
    }

    @PostMapping("/admin/users")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        UserDto createUser = userServices.addUserFromDto(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createUser);
    }
}
