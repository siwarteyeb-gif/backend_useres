package com.rimeh.users.service;

import java.util.List;
import com.rimeh.users.entities.Role;
import com.rimeh.users.entities.User;

public interface UserService {
    User saveUser(User user);
    User addRoleToUser(String username, String rolename);
    Role addRole(Role role);
    User findUserByUsername(String username);
    List<User> findAllUsers();
    Role findRoleByName(String rolename);
}