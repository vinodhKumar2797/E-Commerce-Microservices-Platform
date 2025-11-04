package com.acme.ecommerce.order.shipping;

import com.acme.ecommerce.order.domain.Order;

public interface ShippingStrategy {
    String ship(Order order);
}


