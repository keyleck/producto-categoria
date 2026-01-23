package com.caleb.producto_categoria;

import com.caleb.producto_categoria.entities.Product;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
//import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

@Component
public class ProductValidation implements Validator  {

    @Override
    public boolean supports(Class<?> clazz) {
        return Product.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Product producto = (Product) target;
        if(producto.getNameProduct() == null || producto.getNameProduct().isBlank()){
            errors.rejectValue("nameProduct",null,"nameProduct no debe ser vacio");
        }else if(producto.getNameProduct().trim().length()<3 || producto.getNameProduct().trim().length() > 20){
            errors.rejectValue("nameProduct",null,"Name product debe tener entre 3 y 20 caracteres");
        }

    }
}
