package com.acme.ecommerce.order.builder;

import com.acme.ecommerce.order.domain.Order;
import com.acme.ecommerce.order.domain.OrderItem;
import com.acme.ecommerce.order.domain.OrderStatus;
import com.acme.ecommerce.order.domain.PaymentMethod;
import com.acme.ecommerce.order.domain.ShippingMethod;
import java.math.BigDecimal;
import java.time.Instant;

public class OrderBuilder {
    private final Order order = new Order();

    public OrderBuilder forCustomer(String email) {
        order.setCustomerEmail(email);
        return this;
    }

    public OrderBuilder address(String address) {
        order.setAddress(address);
        return this;
    }

    public OrderBuilder payment(PaymentMethod method) {
        order.setPaymentMethod(method);
        return this;
    }

    public OrderBuilder shipping(ShippingMethod method) {
        order.setShippingMethod(method);
        return this;
    }

    public OrderBuilder addItem(String sku, int qty, BigDecimal price) {
        OrderItem item = new OrderItem();
        item.setSku(sku);
        item.setQuantity(qty);
        item.setPrice(price);
        item.setOrder(order);
        order.getItems().add(item);
        return this;
    }

    public Order build() {
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(Instant.now());
        BigDecimal total = order.getItems().stream()
            .map(i -> i.getPrice().multiply(new BigDecimal(i.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotal(total);
        return order;
    }
}


