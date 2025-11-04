package com.acme.ecommerce.catalog.repo;

import com.acme.ecommerce.catalog.domain.Product;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    @Query("select p from Product p where (:q is null or lower(p.name) like lower(concat('%', :q, '%'))) ")
    Page<Product> search(@Param("q") String q, Pageable pageable);
}


