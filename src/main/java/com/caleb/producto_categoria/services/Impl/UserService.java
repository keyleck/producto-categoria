package com.caleb.producto_categoria.services.Impl;

import com.caleb.producto_categoria.entities.Rol;
import com.caleb.producto_categoria.entities.User;
import com.caleb.producto_categoria.repositories.RolRepository;
import com.caleb.producto_categoria.repositories.UserRepository;
import com.caleb.producto_categoria.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService {

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User findById(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        return userOptional.orElse(null);
    }

    @Override
    public User createUser(User user) {
        Optional<Rol> optionalRol = rolRepository.findByNameRol("ROL_USER");
        List<Rol> roles = new ArrayList<>();
        optionalRol.ifPresent(roles::add);
        if(user.isAdmin()){
            optionalRol = rolRepository.findByNameRol("ROL_ADMIN");
            optionalRol.ifPresent(roles::add);
        }
        user.setRoles(roles);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(User user) {
        return userRepository.save(user);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
