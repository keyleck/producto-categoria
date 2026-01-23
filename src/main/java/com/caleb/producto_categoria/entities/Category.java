package com.caleb.producto_categoria.entities;


import com.caleb.producto_categoria.validation.IsRequired;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity(name="categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idCategory;

    @Column(nullable = false,length = 100)
//    @NotBlank(message = "{NotBlank.category.nameCategory}")
    @IsRequired
    @Size(min=3, max=20, message = "{Size.category.nameCategory}")
    private String nameCategory;

    public Category() {
    }

    public Long getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(Long idCategory) {
        this.idCategory = idCategory;
    }

    public String getNameCategory() {
        return nameCategory;
    }

    public void setNameCategory(String nameCategory) {
        this.nameCategory = nameCategory;
    }
}