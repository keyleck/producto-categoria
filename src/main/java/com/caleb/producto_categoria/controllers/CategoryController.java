package com.caleb.producto_categoria.controllers;

import com.caleb.producto_categoria.entities.Category;
import com.caleb.producto_categoria.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoryService service;

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody Category category, BindingResult result){
        if(result.hasFieldErrors()){
            return validation(result);
        }
        return new ResponseEntity<>(service.createCategory(category), HttpStatus.OK);
    }

    @GetMapping("/list")
    public  ResponseEntity<List<Category>> list(){
        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);
    }

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String,String> errors = new HashMap<>();
        result.getFieldErrors().forEach(err ->
                errors.put(err.getField(),err.getDefaultMessage()));
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
    }
}
