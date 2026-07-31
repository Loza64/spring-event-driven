package com.server.app.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.server.app.common.exceptions.NotFoundException;
import com.server.app.config.RabbitMQConfig;
import com.server.app.domain.dto.product.ProductCreateDto;
import com.server.app.domain.dto.product.ProductEventDto;
import com.server.app.domain.dto.product.ProductResponseDto;
import com.server.app.domain.dto.product.ProductUpdateDto;
import com.server.app.domain.mapper.ProductMapper;
import com.server.app.domain.model.Product;
import com.server.app.repository.CategoryRepository;
import com.server.app.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl {

  private final ProductRepository productRepository;
  private final CategoryRepository categoryRepository;
  private final ProductMapper productMapper;
  private final RabbitTemplate rabbitTemplate;

  @Transactional
  public ProductResponseDto create(ProductCreateDto dto) {
    Product product = productMapper.toEntity(dto);

    product.setCategory(categoryRepository.findById(dto.category().getId())
        .orElseThrow(() -> new NotFoundException("Categoria no encontrada")));

    Product saved = productRepository.save(product);
    ProductResponseDto response = productMapper.toResponse(saved);
    rabbitTemplate.convertAndSend(RabbitMQConfig.PRODUCTO_EVENTS_QUEUE, new ProductEventDto("CREATED", response));

    return response;
  }

  @Transactional
  public ProductResponseDto update(Long id, ProductUpdateDto dto) {
    Product product = productRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

    productMapper.updateEntity(dto, product);

    if (dto.category() != null && dto.category().getId() != null) {
      product.setCategory(categoryRepository.findById(dto.category().getId())
          .orElseThrow(() -> new NotFoundException("Categoria no encontrada")));
    }

    Product saved = productRepository.save(product);
    ProductResponseDto response = productMapper.toResponse(saved);

    rabbitTemplate.convertAndSend(RabbitMQConfig.PRODUCTO_EVENTS_QUEUE,
        new ProductEventDto("UPDATED", response));

    return response;
  }

  @Transactional(readOnly = true)
  public ProductResponseDto findById(Long id) {
    return productRepository.findById(id)
        .map(productMapper::toResponse)
        .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
  }

  @Transactional
  public void delete(Long id) {
    Product product = productRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

    ProductResponseDto response = productMapper.toResponse(product);
    productRepository.delete(product);

    rabbitTemplate.convertAndSend(RabbitMQConfig.PRODUCTO_EVENTS_QUEUE,
        new ProductEventDto("DELETED", response));
  }
}