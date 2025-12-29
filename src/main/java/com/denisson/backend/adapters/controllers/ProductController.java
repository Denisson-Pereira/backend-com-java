package com.denisson.backend.adapters.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.denisson.backend.adapters.dtos.product.CreateProductRequestDTO;
import com.denisson.backend.adapters.dtos.product.ProductResponseDTO;
import com.denisson.backend.application.dtos.CreateProductDTO;
import com.denisson.backend.application.useCases.product.CreateProductUseCase;
import com.denisson.backend.application.useCases.product.GetAllProductsUseCase;
import com.denisson.backend.domain.entities.Product;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final GetAllProductsUseCase getAllProductsUseCase;

    public ProductController(CreateProductUseCase createProductUseCase, GetAllProductsUseCase getAllProductsUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.getAllProductsUseCase = getAllProductsUseCase;
    }

    @PostMapping("")
    public ProductResponseDTO createProduct(@RequestBody @Valid CreateProductRequestDTO dto) {
        CreateProductDTO productDTO = new CreateProductDTO(
                dto.name(),
                dto.price());

        Product product = createProductUseCase.execute(productDTO);

        ProductResponseDTO response = new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice());

        return response;
    }

    @GetMapping("")
    public List<ProductResponseDTO> getAll() {
        List<Product> products = getAllProductsUseCase.execute();

        List<ProductResponseDTO> response = products.stream()
                .map(product -> new ProductResponseDTO(product.getId(), product.getName(), product.getPrice()))
                .toList();

        return response;
    }

}
