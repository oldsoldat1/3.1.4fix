package org.spring.rest.kata_rest.configs;

import org.spring.rest.kata_rest.entity.Role;
import org.spring.rest.kata_rest.entity.User;
import org.spring.rest.kata_rest.services.UserServices;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserServices userServices;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(PasswordEncoder passwordEncoder, UserServices userServices) {
        this.passwordEncoder = passwordEncoder;
        this.userServices = userServices;
    }

    @Override
    @Transactional
    public void run(String... args) {
        // Сначала создаем роли, если их нет
        Role adminRole = userServices.findRoleByName("ADMIN");
        Role userRole = userServices.findRoleByName("USER");

        if (adminRole == null) {
            adminRole = new Role("ADMIN");
            userServices.addRole(adminRole);
        }

        if (userRole == null) {
            userRole = new Role("USER");
            userServices.addRole(userRole);
        }

        // Создаем админа
        if (userServices.findByEmail("admin@mail.com") == null) {
            User admin = new User();
            admin.setEmail("admin@mail.com");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setFirstNameUser("Admin");
            admin.setSecondNameUser("Adminov");
            admin.setPhoneNumberUser("11111111111");
            admin.setAge(30);

            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            admin.setRoles(roles);

            userServices.addUser(admin);
            System.out.println("Admin user created: admin@mail.com");
        }

        // Создаем обычного пользователя
        if (userServices.findByEmail("user@mail.com") == null) {
            User user = new User();
            user.setEmail("user@mail.com");
            user.setPassword(passwordEncoder.encode("user"));
            user.setFirstNameUser("John");
            user.setSecondNameUser("Doe");
            user.setPhoneNumberUser("22222222222");
            user.setAge(25);

            Set<Role> roles = new HashSet<>();
            roles.add(userRole);
            user.setRoles(roles);

            userServices.addUser(user);
            System.out.println("Regular user created: user@mail.com");
        }
    }
}