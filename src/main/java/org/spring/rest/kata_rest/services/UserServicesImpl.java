package org.spring.rest.kata_rest.services;

import org.spring.rest.kata_rest.dao.UserDao;
import org.spring.rest.kata_rest.dto.UserDto;
import org.spring.rest.kata_rest.entity.Role;
import org.spring.rest.kata_rest.entity.User;

import org.spring.rest.kata_rest.exception.EmailAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServicesImpl implements UserServices {

    private final UserDao userDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserServicesImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    private UserDto convertToDto(User user) {
        if (user == null)  return null;

        return new UserDto(
                user.getId(),
                user.getFirstNameUser(),
                user.getSecondNameUser(),
                user.getEmail(),
                user.getPhoneNumberUser(),
                user.getAge(),
                user.getRoles()
        );
    }

    private User convertToEntity(UserDto userDto) {
        if (userDto == null) return null;

        User user = new User();
        user.setId(userDto.getId());
        user.setFirstNameUser(userDto.getFirstNameUser());  // Изменено
        user.setSecondNameUser(userDto.getSecondNameUser()); // Изменено
        user.setEmail(userDto.getEmail());
        user.setPhoneNumberUser(userDto.getPhoneNumberUser());
        user.setAge(userDto.getAge());
        user.setPassword(userDto.getPassword());
        user.setRoles(userDto.getRoles());
        return user;
    }

    @Override
    public void addUser(User user) {
        userDao.addUser(user);
    }

    @Override
    public UserDto addUserFromDto(UserDto userDto) {
        // Проверка на существующий email
        if (findByEmail(userDto.getEmail()) != null) {
            throw new EmailAlreadyExistsException("Email already exists: " + userDto.getEmail());
        }

        User user = convertToEntity(userDto);

        // Кодируем пароль
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        // Обрабатываем роли
        if (user.getRoles() != null && !user.getRoles().isEmpty()) {
            Set<Role> managedRoles = new HashSet<>();
            for (Role role : user.getRoles()) {
                Role existingRole = findRoleByName(role.getName());
                if (existingRole != null) {
                    managedRoles.add(existingRole);
                }
            }
            user.setRoles(managedRoles);
        }

        userDao.addUser(user);
        return convertToDto(user);
    }



    @Override
    public void updateUser(User user) {
        userDao.updateUser(user);
    }

    @Override
    public UserDto updateUserFromDto(int id, UserDto userDto) {
        //проверяем существование пользователя
        User existingUser = getUser(id);
        if (existingUser == null) {
            throw new UsernameNotFoundException("User not found with id: " + id);
        }

        //проверяем уникальность email
        User userWithSameEmail = findByEmail(userDto.getEmail());
        if (userWithSameEmail != null && userWithSameEmail.getId() != id) {
            throw new EmailAlreadyExistsException("Email already exists: " + userDto.getEmail());
        }

        //обновляем ВСЕ поля
        existingUser.setFirstNameUser(userDto.getFirstNameUser());
        existingUser.setSecondNameUser(userDto.getSecondNameUser());
        existingUser.setEmail(userDto.getEmail());
        existingUser.setPhoneNumberUser(userDto.getPhoneNumberUser());
        existingUser.setAge(userDto.getAge());

        // Обновляем пароль только если он предоставлен
        if (userDto.getPassword() != null && !userDto.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }

        //обновляем роли
        if (userDto.getRoles() != null && !userDto.getRoles().isEmpty()) {
            Set<Role> managedRoles = new HashSet<>();
            for (Role role : userDto.getRoles()) {
                Role existingRole = findRoleByName(role.getName());
                if (existingRole != null) {
                    managedRoles.add(existingRole);
                }
            }
            existingUser.setRoles(managedRoles);
        }

        userDao.updateUser(existingUser);
        return convertToDto(existingUser);
    }

    @Override
    public void removeUser(int id) {
        User user = getUser(id);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with id: " + id);
        }
        userDao.removeUser(id);
    }

    @Override
    public User getUser(int id) {
        return userDao.getUser(id);
    }

    @Override
    public UserDto getUserDto(int id) {
        User user = getUser(id);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with id: " + id);
        }
        return convertToDto(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    @Override
    public List<UserDto> getAllUserDto() {
        return userDao.getAllUsers().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public User findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userDao.findByEmail(email);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with email: " + email);
        }
        return user;
    }

    @Override
    public Role findRoleByName(String name) {
        return userDao.findRoleByName(name);
    }

    @Override
    public void addRole(Role role) {
        userDao.addRole(role);
    }

}