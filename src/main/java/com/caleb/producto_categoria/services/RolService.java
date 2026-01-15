package com.caleb.producto_categoria.services;

import com.caleb.producto_categoria.entities.Rol;
import com.caleb.producto_categoria.repositories.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolService implements IRolService{
    @Autowired
    private RolRepository rolRepository;

    @Override
    public Rol findById(Long id) {
        Optional<Rol> optionalRol = rolRepository.findById(id);
        return optionalRol.orElse(null);
    }

    @Override
    public Rol create(Rol rol) {
        return rolRepository.save(rol);
    }

    @Override
    public void delete(Long id) {
        rolRepository.deleteById(id);
    }

    @Override
    public List<Rol> findAll() {
       return rolRepository.findAll();
    }

    @Override
    public Rol update(Rol rol) {
       return rolRepository.save(rol);
    }

    @Override
    public Optional<Rol> findByName(String name) {
        return rolRepository.findByNameRol(name);
    }
}
