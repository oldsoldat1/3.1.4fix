package org.spring.rest.kata_rest.dto;

import org.spring.rest.kata_rest.entity.Role;

import java.util.Set;

public class UserDto {
    private Integer id;
    private String firstNameUser;   // Изменено с firstUserName
    private String secondNameUser;  // Изменено с secondUserName
    private String email;
    private String phoneNumberUser;
    private Integer age;
    private String password;
    private Set<Role> roles;

    // Конструктор
    public UserDto(Integer id, String firstNameUser, String secondNameUser,
                   String email, String phoneNumberUser, Integer age, Set<Role> roles) {
        this.id = id;
        this.firstNameUser = firstNameUser;
        this.secondNameUser = secondNameUser;
        this.email = email;
        this.phoneNumberUser = phoneNumberUser;
        this.age = age;
        this.roles = roles;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getFirstNameUser() { return firstNameUser; }
    public void setFirstNameUser(String firstNameUser) { this.firstNameUser = firstNameUser; }

    public String getSecondNameUser() { return secondNameUser; }
    public void setSecondNameUser(String secondNameUser) { this.secondNameUser = secondNameUser; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumberUser() { return phoneNumberUser; }
    public void setPhoneNumberUser(String phoneNumberUser) { this.phoneNumberUser = phoneNumberUser; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }
}