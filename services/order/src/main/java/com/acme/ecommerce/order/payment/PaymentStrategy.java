package com.acme.ecommerce.order.payment;

import com.acme.ecommerce.order.domain.Order;

public interface PaymentStrategy {
    boolean pay(Order order, String tokenOrNonce);
}


