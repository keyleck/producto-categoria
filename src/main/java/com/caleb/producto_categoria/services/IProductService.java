package com.caleb.producto_categoria.services;

import com.caleb.producto_categoria.entities.Category;
import com.caleb.producto_categoria.entities.Product;

import java.util.List;

public interface IProductService {
    Product  findProductById(Long id);
    List<Product> findall();
    Product createProduct(Product product);
    Product updateProduct(Product product);
    void deleteProduct(Long id);
}
