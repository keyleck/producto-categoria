package com.caleb.producto_categoria.services;

import com.caleb.producto_categoria.entities.Category;
import com.caleb.producto_categoria.entities.Product;

import java.util.List;

public interface IProductService {
    Category  findCategoryById(Long id);
    List<Category> findall();
    Product createProduct(Product product);
    Product updateProduct(Product product);
    void deleteCategory(Long id);
}
