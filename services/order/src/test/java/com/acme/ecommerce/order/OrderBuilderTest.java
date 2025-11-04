package com.acme.ecommerce.order;

import static org.assertj.core.api.Assertions.assertThat;

import com.acme.ecommerce.order.builder.OrderBuilder;
import com.acme.ecommerce.order.domain.Order;
import com.acme.ecommerce.order.domain.PaymentMethod;
import com.acme.ecommerce.order.domain.ShippingMethod;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class OrderBuilderTest {
    @Test
    void builds_order_total() {
        Order order = new OrderBuilder()
                .forCustomer("u@example.com")
                .address("addr")
                .payment(PaymentMethod.CARD)
                .shipping(ShippingMethod.STANDARD)
                .addItem("SKU1", 2, new BigDecimal("10.00"))
                .addItem("SKU2", 1, new BigDecimal("5.50"))
                .build();
        assertThat(order.getTotal()).isEqualByComparingTo("25.50");
        assertThat(order.getItems()).hasSize(2);
    }
}


