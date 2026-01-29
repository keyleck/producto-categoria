package com.caleb.producto_categoria.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ExistsByUsernameValidation.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExistsByUsername {
    String message() default  " already exists in db";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
