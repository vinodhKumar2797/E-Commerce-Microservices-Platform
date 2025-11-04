package com.acme.ecommerce.order.shipping.impl;

import com.acme.ecommerce.order.domain.Order;
import com.acme.ecommerce.order.shipping.ShippingStrategy;

public class StandardShippingStrategy implements ShippingStrategy {
    @Override
    public String ship(Order order) {
        return "STD-" + order.getId();
    }
}


