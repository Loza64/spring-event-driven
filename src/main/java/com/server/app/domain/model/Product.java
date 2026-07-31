package com.server.app.domain.model;

import com.server.app.domain.model.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Table(name = "products")
@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String nombre;

  @Column(nullable = false)
  private BigDecimal precio;

  @Column(nullable = false)
  private Integer stock;

  @ManyToOne(optional = false)
  @JoinColumn(name = "categoria_id")
  private Category category;
}