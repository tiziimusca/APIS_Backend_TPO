package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.User;

public interface UserService {
    User createUser(User user);

    User getUserById(Long id);

    List<User> getAllUsers();

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
