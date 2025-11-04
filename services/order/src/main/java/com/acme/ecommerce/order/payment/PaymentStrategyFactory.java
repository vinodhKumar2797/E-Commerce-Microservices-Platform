package com.acme.ecommerce.order.payment;

import com.acme.ecommerce.order.domain.PaymentMethod;
import com.acme.ecommerce.order.payment.impl.CardPaymentStrategy;
import com.acme.ecommerce.order.payment.impl.CodPaymentStrategy;
import com.acme.ecommerce.order.payment.impl.WalletPaymentStrategy;

public final class PaymentStrategyFactory {
    private PaymentStrategyFactory() {}

    public static PaymentStrategy get(PaymentMethod method) {
        return switch (method) {
            case CARD -> new CardPaymentStrategy();
            case COD -> new CodPaymentStrategy();
            case WALLET -> new WalletPaymentStrategy();
        };
    }
}


