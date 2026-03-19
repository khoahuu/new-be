package com.nguyenhuuanhkhoa.news_backend.service;

import java.util.List;
import java.util.Optional;

import com.nguyenhuuanhkhoa.news_backend.entity.User;

public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    Optional<User> getUserByUsername(String username);
    User createUser(User user);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
}
