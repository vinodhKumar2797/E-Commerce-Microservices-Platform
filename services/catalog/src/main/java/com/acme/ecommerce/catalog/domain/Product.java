package com.acme.ecommerce.catalog.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String sku;

    private String name;

    @Enumerated(EnumType.STRING)
    private ProductType type;

    private BigDecimal price;

    private String downloadUrl; // for digital

    private Double weightKg; // for physical

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;
}


