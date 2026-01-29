package com.caleb.producto_categoria.services.Impl;

import com.caleb.producto_categoria.entities.Category;
import com.caleb.producto_categoria.repositories.CategoryRepository;
import com.caleb.producto_categoria.services.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService implements ICategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category findById(Long id) {
        return null;
    }

    @Override
    public void deleteCategory(Long id) {

    }

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category createCategory(Category category) {
       return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Category category) {
        return null;
    }
}
