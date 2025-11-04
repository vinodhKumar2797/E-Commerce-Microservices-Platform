package com.acme.ecommerce.catalog.web;

import com.acme.ecommerce.catalog.domain.Category;
import com.acme.ecommerce.catalog.domain.Product;
import com.acme.ecommerce.catalog.factory.ProductFactory;
import com.acme.ecommerce.catalog.repo.ProductRepository;
import com.acme.ecommerce.catalog.web.dto.ProductDtos.ProductRequest;
import com.acme.ecommerce.catalog.web.dto.ProductDtos.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public Page<ProductResponse> list(@RequestParam(value = "query", required = false) String query,
                                      @RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.search(query, pageable).map(this::toResponse);
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        Category category = null;
        if (request.categoryId() != null) {
            category = new Category();
            category.setId(request.categoryId());
        }
        Product p = ProductFactory.fromRequest(request, category);
        Product saved = productRepository.save(p);
        return ResponseEntity.created(URI.create("/products/" + saved.getId())).body(toResponse(saved));
    }

    @GetMapping("/{sku}")
    public ResponseEntity<ProductResponse> get(@PathVariable String sku) {
        return productRepository.findBySku(sku)
                .map(p -> ResponseEntity.ok(toResponse(p)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{sku}")
    public ResponseEntity<Void> delete(@PathVariable String sku) {
        return productRepository.findBySku(sku)
                .map(p -> { productRepository.delete(p); return ResponseEntity.noContent().build(); })
                .orElse(ResponseEntity.notFound().build());
    }

    private ProductResponse toResponse(Product p) {
        Long categoryId = p.getCategory() == null ? null : p.getCategory().getId();
        return new ProductResponse(p.getId(), p.getSku(), p.getName(), p.getType(), p.getPrice(), p.getDownloadUrl(), p.getWeightKg(), categoryId);
    }
}


