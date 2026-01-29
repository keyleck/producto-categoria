package com.caleb.producto_categoria.services.Impl;

import com.caleb.producto_categoria.entities.Product;
import com.caleb.producto_categoria.repositories.ProductRepository;
import com.caleb.producto_categoria.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements IProductService {
    @Autowired
    private ProductRepository repository;

    @Override
    public Product findProductById(Long id) {
        Optional<Product> productOptional = repository.findById(id);
        return productOptional.orElse(null);
    }

    @Override
    public List<Product> findall() {
        return repository.findAll();
    }

    @Override
    public Product createProduct(Product product) {
        return repository.save(product);
    }

    @Override
    public Product updateProduct(Product product) {
        return  repository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}
