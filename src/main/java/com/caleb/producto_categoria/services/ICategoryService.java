package com.caleb.producto_categoria.services;

import com.caleb.producto_categoria.entities.Category;

import java.util.List;

public interface ICategoryService {
    Category findById(Long id);
    void deleteCategory(Long id);
    List<Category> findAll();
    Category createCategory(Category category);
    Category updateCategory(Category category);
}
