package com.server.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.server.app.common.exceptions.ConfictException;
import com.server.app.common.exceptions.NotFoundException;
import com.server.app.domain.dto.category.CategoryCreateDto;
import com.server.app.domain.dto.category.CategoryResponseDto;
import com.server.app.domain.dto.category.CategoryUpdateDto;
import com.server.app.domain.mapper.CategoryMapper;
import com.server.app.domain.model.Category;
import com.server.app.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl {

  private final CategoryRepository repository;
  private final CategoryMapper mapper;

  @Transactional
  public CategoryResponseDto create(CategoryCreateDto dto) {
    Category category = mapper.toEntity(dto);
    return mapper.toResponse(repository.save(category));
  }

  @Transactional
  public CategoryResponseDto update(Long id, CategoryUpdateDto dto) {
    Category category = repository.findById(id)
        .orElseThrow(() -> new NotFoundException("Categoria no encontrada con ID: " + id));

    mapper.updateEntity(dto, category);
    return mapper.toResponse(repository.save(category));
  }

  @Transactional(readOnly = true)
  public CategoryResponseDto findById(Long id) {
    return repository.findById(id)
        .map(mapper::toResponse)
        .orElseThrow(() -> new NotFoundException("Categoria no encontrada con ID: " + id));
  }

  @Transactional
  public void delete(Long id) {
    Category category = repository.findById(id)
        .orElseThrow(() -> new NotFoundException("Categoria no encontrada con ID: " + id));

    if (category.getDeletedAt() != null) {
      throw new ConfictException("La categoria ya se encuentra eliminada");
    }

    category.setDeletedAt(java.time.LocalDateTime.now());
    repository.save(category);
  }
}