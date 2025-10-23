package com.tyagi.tyagiinternationals.service;

import java.util.List;

import com.tyagi.tyagiinternationals.model.User;


public interface IUserService {
    User registerUser(User user);
    List<User> getUsers();
    void deleteUser(String email);
    User getUser(String email);
}
