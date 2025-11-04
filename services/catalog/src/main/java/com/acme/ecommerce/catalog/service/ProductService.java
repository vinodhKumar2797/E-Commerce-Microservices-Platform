package com.acme.ecommerce.catalog.service;

import com.acme.ecommerce.catalog.domain.Product;
import com.acme.ecommerce.catalog.repo.ProductRepository;
import java.util.Optional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<Product> search(String q, Pageable pageable) {
        return productRepository.search(q, pageable);
    }

    @Cacheable(cacheNames = "product", key = "#sku")
    public Optional<Product> findBySku(String sku) {
        return productRepository.findBySku(sku);
    }

    @CachePut(cacheNames = "product", key = "#result.sku")
    public Product save(Product p) {
        return productRepository.save(p);
    }

    @CacheEvict(cacheNames = "product", key = "#sku")
    public void deleteBySku(String sku) {
        productRepository.findBySku(sku).ifPresent(productRepository::delete);
    }
}


