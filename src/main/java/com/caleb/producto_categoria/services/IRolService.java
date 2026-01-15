package com.caleb.producto_categoria.services;

import com.caleb.producto_categoria.entities.Rol;

import java.util.List;
import java.util.Optional;

public interface IRolService {
    Rol findById(Long id);
    Rol create(Rol rol);
    void delete(Long id);
    List<Rol> findAll();
    Rol update(Rol rol);
    Optional<Rol> findByName(String name);
}
