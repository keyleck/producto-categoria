package com.caleb.producto_categoria.controllers;

import com.caleb.producto_categoria.entities.Category;
import com.caleb.producto_categoria.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoryService service;

    @PostMapping("/create")
    public ResponseEntity<Category> create(@RequestBody Category category){
        return new ResponseEntity<>(service.createCategory(category), HttpStatus.OK);
    }

    @GetMapping("/list")
    public  ResponseEntity<List<Category>> list(){
        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);
    }
}
