package com.rimeh.users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.rimeh.users.entities.Role;
import com.rimeh.users.entities.User;
import com.rimeh.users.service.UserService;
import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class UsersMicroservicesApplication {

    @Autowired
    UserService userService;

    @Autowired
    PasswordEncoder passwordEncoder; // vient de SecurityBeansConfiguration

   /* @PostConstruct
    void init_users() {
        if (userService.findRoleByName("ADMIN") == null) {
            userService.addRole(new Role(null, "ADMIN"));
        }
        if (userService.findRoleByName("USER") == null) {
            userService.addRole(new Role(null, "USER"));
        }
        if (userService.findUserByUsername("admin") == null) {
            userService.saveUser(new User(null, "admin", "123", true, null));
            userService.addRoleToUser("admin", "ADMIN");
            userService.addRoleToUser("admin", "USER");
        }
        if (userService.findUserByUsername("rimeh") == null) {
            userService.saveUser(new User(null, "rimeh", "123", true, null));
            userService.addRoleToUser("rimeh", "USER");
        }
        if (userService.findUserByUsername("siwar") == null) {
            userService.saveUser(new User(null, "siwar", "123", true, null));
        }
    }*/

    public static void main(String[] args) {
        SpringApplication.run(UsersMicroservicesApplication.class, args);
    }
}