package com.denisson.backend.application.useCases.product;

import com.denisson.backend.application.dtos.CreateProductDTO;
import com.denisson.backend.domain.entities.Product;
import com.denisson.backend.domain.repositories.IProductRepository;

public class CreateProductUseCase {
    private final IProductRepository repository;

    public CreateProductUseCase(IProductRepository repository) {
        this.repository = repository;
    }

    public Product execute(CreateProductDTO dto) {

        Product product = new Product(
            dto.name(),
            dto.price()
        );

        return repository.save(product);
    }
}
