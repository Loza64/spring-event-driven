package com.server.app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.app.domain.dto.category.CategoryCreateDto;
import com.server.app.domain.dto.category.CategoryResponseDto;
import com.server.app.domain.dto.category.CategoryUpdateDto;
import com.server.app.service.CategoryServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

  private final CategoryServiceImpl categoryService;

  @GetMapping("/{id}")
  public ResponseEntity<CategoryResponseDto> findById(@PathVariable Long id) {
    return ResponseEntity.ok(categoryService.findById(id));
  }

  @PostMapping
  public ResponseEntity<CategoryResponseDto> create(@Valid @RequestBody CategoryCreateDto dto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.create(dto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<CategoryResponseDto> update(
      @PathVariable Long id,
      @Valid @RequestBody CategoryUpdateDto dto) {
    return ResponseEntity.ok(categoryService.update(id, dto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    categoryService.delete(id);
    return ResponseEntity.noContent().build();
  }
}