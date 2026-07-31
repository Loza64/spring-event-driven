package com.server.app.domain.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.server.app.domain.dto.category.CategoryCreateDto;
import com.server.app.domain.dto.category.CategoryResponseDto;
import com.server.app.domain.dto.category.CategoryUpdateDto;
import com.server.app.domain.model.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

  @Mapping(target = "id", ignore = true)
  Category toEntity(CategoryCreateDto dto);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "deletedAt", ignore = true)
  void updateEntity(CategoryUpdateDto dto, @MappingTarget Category entity);

  CategoryResponseDto toResponse(Category category);
}
