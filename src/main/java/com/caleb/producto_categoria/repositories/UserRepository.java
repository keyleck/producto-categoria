package com.caleb.producto_categoria.repositories;

import com.caleb.producto_categoria.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);
}
