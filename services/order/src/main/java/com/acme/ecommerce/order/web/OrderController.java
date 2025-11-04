package com.acme.ecommerce.order.web;

import com.acme.ecommerce.order.domain.Order;
import com.acme.ecommerce.order.service.OrderService;
import com.acme.ecommerce.order.web.dto.OrderDtos.CreateOrderRequest;
import com.acme.ecommerce.order.web.dto.OrderDtos.PayRequest;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateOrderRequest req) {
        var items = req.items().stream()
                .map(i -> new OrderService.ItemRequest(i.sku(), i.qty(), i.price()))
                .collect(Collectors.toList());
        Order created = orderService.create(req.email(), req.address(), req.paymentMethod(), req.shippingMethod(), items);
        return ResponseEntity.created(URI.create("/orders/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> get(@PathVariable Long id) {
        return orderService.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<Order> pay(@PathVariable Long id, @Valid @RequestBody PayRequest req) {
        return orderService.pay(id, req.tokenOrNonce()).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/ship")
    public ResponseEntity<Order> ship(@PathVariable Long id) {
        return orderService.ship(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Order> cancel(@PathVariable Long id) {
        return orderService.cancel(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}


