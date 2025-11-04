package com.acme.ecommerce.catalog.factory;

import com.acme.ecommerce.catalog.domain.Category;
import com.acme.ecommerce.catalog.domain.Product;
import com.acme.ecommerce.catalog.domain.ProductType;
import com.acme.ecommerce.catalog.web.dto.ProductDtos.ProductRequest;

public final class ProductFactory {
    private ProductFactory() {}

    public static Product fromRequest(ProductRequest req, Category category) {
        Product p = new Product();
        p.setSku(req.sku());
        p.setName(req.name());
        p.setType(req.type());
        p.setPrice(req.price());
        p.setCategory(category);
        if (req.type() == ProductType.DIGITAL) {
            p.setDownloadUrl(req.downloadUrl());
            p.setWeightKg(null);
        } else {
            p.setWeightKg(req.weightKg());
            p.setDownloadUrl(null);
        }
        return p;
    }
}


