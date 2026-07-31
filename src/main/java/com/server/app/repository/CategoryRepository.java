package com.server.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.server.app.domain.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}