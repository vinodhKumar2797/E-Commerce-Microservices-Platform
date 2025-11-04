package com.acme.ecommerce.catalog;

import static org.assertj.core.api.Assertions.assertThat;

import com.acme.ecommerce.catalog.domain.ProductType;
import com.acme.ecommerce.catalog.web.dto.ProductDtos.ProductRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;

import java.math.BigDecimal;
import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductControllerTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    void create_get_delete_product() {
        ProductRequest req = new ProductRequest("SKU-1", "Phone", ProductType.PHYSICAL, new BigDecimal("599.99"), null, 0.2, null);
        ResponseEntity<Map> create = rest.postForEntity("/products", req, Map.class);
        assertThat(create.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        ResponseEntity<Map> get = rest.getForEntity("/products/SKU-1", Map.class);
        assertThat(get.getStatusCode()).isEqualTo(HttpStatus.OK);

        rest.delete("/products/SKU-1");
        ResponseEntity<Map> get2 = rest.getForEntity("/products/SKU-1", Map.class);
        assertThat(get2.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void search_products_page() {
        ResponseEntity<String> resp = rest.exchange(
                "/products?query=phone&page=0&size=20",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<String>() {}
        );
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}


