package com.caleb.producto_categoria.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity(name="products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idProduct;

    private String nameProduct;

    @ManyToMany
    @JoinTable(
            name="products_categories",
            joinColumns = @JoinColumn(name="id_product"),
            inverseJoinColumns = @JoinColumn(name="id_category")
    )
    private List<Category> categories;
}
