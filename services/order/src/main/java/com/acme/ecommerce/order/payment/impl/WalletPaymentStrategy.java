package com.acme.ecommerce.order.payment.impl;

import com.acme.ecommerce.order.domain.Order;
import com.acme.ecommerce.order.payment.PaymentStrategy;

public class WalletPaymentStrategy implements PaymentStrategy {
    @Override
    public boolean pay(Order order, String tokenOrNonce) {
        return tokenOrNonce != null && tokenOrNonce.startsWith("wallet_");
    }
}


