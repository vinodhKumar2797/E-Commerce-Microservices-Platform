package com.acme.ecommerce.catalog.web.dto;

import com.acme.ecommerce.catalog.domain.ProductType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public final class ProductDtos {
    private ProductDtos() {}

    public record ProductRequest(
            @NotBlank String sku,
            @NotBlank String name,
            @NotNull ProductType type,
            @NotNull @Min(0) BigDecimal price,
            String downloadUrl,
            Double weightKg,
            Long categoryId
    ) {}

    public record ProductResponse(Long id, String sku, String name, ProductType type, BigDecimal price, String downloadUrl, Double weightKg, Long categoryId) {}
}


