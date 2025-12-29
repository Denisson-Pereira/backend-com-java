package com.denisson.backend.application.useCases.product;

import java.util.List;

import com.denisson.backend.domain.entities.Product;
import com.denisson.backend.domain.repositories.IProductRepository;

public class GetAllProductsUseCase {
    private final IProductRepository repository;

    public GetAllProductsUseCase(IProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> execute() {
        return repository.findAll();
    }
}
