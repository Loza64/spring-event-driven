package com.server.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.server.app.domain.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}