package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.model.User;

import java.util.List;

public interface UserDataAccess {
    public List<User> getAllUsers();
    public User createUser(User user);
    public User findByEmail(String username);
    public User findById(Integer id);
    public User editUser(User u);
    public void deleteUser(Integer userId);
}
