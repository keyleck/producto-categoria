package com.caleb.producto_categoria.services;

import com.caleb.producto_categoria.entities.User;

import java.util.List;

public interface IUserService {
    User findById(Long id);
    User createUser(User user);
    void deleteUser(Long id);
    List<User> findAll();
    User update(User user);
    boolean existsByUsername(String username);
}
