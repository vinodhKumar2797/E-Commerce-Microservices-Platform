package com.acme.ecommerce.order.web.dto;

import com.acme.ecommerce.order.domain.PaymentMethod;
import com.acme.ecommerce.order.domain.ShippingMethod;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

public final class OrderDtos {
    private OrderDtos() {}

    public record CreateOrderRequest(
            @NotBlank String email,
            @NotBlank String address,
            @NotNull PaymentMethod paymentMethod,
            @NotNull ShippingMethod shippingMethod,
            @NotEmpty List<Item> items
    ) {}

    public record Item(@NotBlank String sku, int qty, @NotNull BigDecimal price) {}

    public record PayRequest(@NotBlank String tokenOrNonce) {}
}


