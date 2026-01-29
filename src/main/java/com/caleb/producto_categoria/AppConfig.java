package com.caleb.producto_categoria;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.validation.beanvalidation.SpringConstraintValidatorFactory;

@Configuration
@PropertySource("classpath:messages.properties")
public class AppConfig {
    @Autowired
    private AutowireCapableBeanFactory beanFactory;  // ← Spring lo inyecta automáticamente

    @Bean
    @Primary  // ← importante para que sobreescriba el default de Spring Boot
    public LocalValidatorFactoryBean validator() {
        LocalValidatorFactoryBean validatorFactory = new LocalValidatorFactoryBean();

        // Esto es lo clave: forzamos que use la factory de Spring que inyecta dependencias
        validatorFactory.setConstraintValidatorFactory(
                new SpringConstraintValidatorFactory(beanFactory)
        );

        return validatorFactory;
    }
}
