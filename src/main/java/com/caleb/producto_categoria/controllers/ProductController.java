package com.caleb.producto_categoria.controllers;

//import com.caleb.producto_categoria.ProductValidation;
import com.caleb.producto_categoria.ProductValidation;
import com.caleb.producto_categoria.entities.Product;
import com.caleb.producto_categoria.services.IProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private IProductService serviceProduct;

    @Autowired
    private ProductValidation productValidation;

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody Product product, BindingResult result){
        productValidation.validate(product,result);
        if(result.hasFieldErrors()){
           return validation(result);
        }
        return new ResponseEntity<>(serviceProduct.createProduct(product), HttpStatus.CREATED);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Product>> list(){
        return new ResponseEntity<List<Product>>(serviceProduct.findall(),HttpStatus.OK);
    }

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String,String> errors = new HashMap<>();
        result.getFieldErrors().forEach(err ->
                errors.put(err.getField(),err.getDefaultMessage()));
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
    }

}

