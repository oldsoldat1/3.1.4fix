package org.spring.rest.kata_rest.services;

import org.spring.rest.kata_rest.dto.UserDto;
import org.spring.rest.kata_rest.entity.Role;
import org.spring.rest.kata_rest.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserServices extends UserDetailsService {

    void addUser(User user);

    UserDto addUserFromDto(UserDto userDto);

    void updateUser(User user);

    UserDto updateUserFromDto(int id, UserDto userDto);

    void removeUser(int id);

    User getUser(int id);

    UserDto getUserDto(int id);

    List<User> getAllUsers();

    List<UserDto> getAllUserDto();

    User findByEmail(String email);

    Role findRoleByName(String name);

    void addRole(Role role);



}
