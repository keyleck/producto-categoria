package com.caleb.producto_categoria.controllers;

import com.caleb.producto_categoria.entities.Rol;
import com.caleb.producto_categoria.services.Impl.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rol")
public class RolController {
    @Autowired
    private RolService rolService;

    @PostMapping
    public ResponseEntity<Rol> create(@RequestBody Rol rol){
        return new ResponseEntity<>(rolService.create(rol), HttpStatus.OK);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Rol>> list(){
        return new ResponseEntity<>(rolService.findAll(),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        rolService.delete(id);
        return new ResponseEntity<>("rol deleted", HttpStatus.OK);
    }
}
