package com.denisson.backend.domain.entities;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {
    private Long id;
    private String name;
    private BigDecimal price;

    public Product(String name, BigDecimal price) {
        this.name = Objects.requireNonNull(name, "name é obrigatório");
        this.price = Objects.requireNonNull(price, "price é obrigatório");
    }

    public Product(Long id, String name, BigDecimal price) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "name é obrigatório");
        this.price = Objects.requireNonNull(price, "price é obrigatório");
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

}
