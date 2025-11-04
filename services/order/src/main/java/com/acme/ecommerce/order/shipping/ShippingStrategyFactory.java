package com.acme.ecommerce.order.shipping;

import com.acme.ecommerce.order.domain.ShippingMethod;
import com.acme.ecommerce.order.shipping.impl.ExpeditedShippingStrategy;
import com.acme.ecommerce.order.shipping.impl.StandardShippingStrategy;

public final class ShippingStrategyFactory {
    private ShippingStrategyFactory() {}

    public static ShippingStrategy get(ShippingMethod method) {
        return switch (method) {
            case STANDARD -> new StandardShippingStrategy();
            case EXPEDITED -> new ExpeditedShippingStrategy();
        };
    }
}


