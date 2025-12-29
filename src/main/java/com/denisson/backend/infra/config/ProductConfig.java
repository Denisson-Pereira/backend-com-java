package com.denisson.backend.infra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.denisson.backend.application.useCases.product.CreateProductUseCase;
import com.denisson.backend.application.useCases.product.GetAllProductsUseCase;
import com.denisson.backend.domain.repositories.IProductRepository;

@Configuration
public class ProductConfig {

    private final IProductRepository repository;

    public ProductConfig(IProductRepository repository) {
        this.repository = repository;
    }

    @Bean
    CreateProductUseCase createProductUseCase() {
        return new CreateProductUseCase(repository);
    }

    @Bean
    GetAllProductsUseCase getAllProductsUseCase() {
        return new GetAllProductsUseCase(repository);
    }

}
