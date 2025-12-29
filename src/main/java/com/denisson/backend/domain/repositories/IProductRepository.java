package com.denisson.backend.domain.repositories;

import java.util.List;

import com.denisson.backend.domain.entities.Product;

public interface IProductRepository {
    Product save(Product product);

    List<Product> findAll();
}
