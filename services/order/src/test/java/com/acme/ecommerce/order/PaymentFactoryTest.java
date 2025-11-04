package com.acme.ecommerce.order;

import static org.assertj.core.api.Assertions.assertThat;

import com.acme.ecommerce.order.domain.Order;
import com.acme.ecommerce.order.domain.PaymentMethod;
import com.acme.ecommerce.order.payment.PaymentStrategyFactory;
import org.junit.jupiter.api.Test;

class PaymentFactoryTest {
    @Test
    void returns_strategies_and_pays() {
        Order dummy = new Order();
        assertThat(PaymentStrategyFactory.get(PaymentMethod.CARD).pay(dummy, "tok")).isTrue();
        assertThat(PaymentStrategyFactory.get(PaymentMethod.COD).pay(dummy, null)).isTrue();
        assertThat(PaymentStrategyFactory.get(PaymentMethod.WALLET).pay(dummy, "wallet_123")).isTrue();
        assertThat(PaymentStrategyFactory.get(PaymentMethod.WALLET).pay(dummy, "no")).isFalse();
    }
}


