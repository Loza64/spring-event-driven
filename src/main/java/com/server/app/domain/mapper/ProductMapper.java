package com.server.app.domain.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.server.app.domain.dto.product.ProductCreateDto;
import com.server.app.domain.dto.product.ProductResponseDto;
import com.server.app.domain.dto.product.ProductUpdateDto;
import com.server.app.domain.model.Product;

@Mapper(componentModel = "spring", uses = { CategoryMapper.class })
public interface ProductMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "category", ignore = true)
  Product toEntity(ProductCreateDto dto);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "category", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "deletedAt", ignore = true)
  void updateEntity(ProductUpdateDto dto, @MappingTarget Product entity);

  ProductResponseDto toResponse(Product product);
}
