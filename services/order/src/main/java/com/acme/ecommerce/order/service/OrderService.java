package com.acme.ecommerce.order.service;

import com.acme.ecommerce.order.builder.OrderBuilder;
import com.acme.ecommerce.order.domain.Order;
import com.acme.ecommerce.order.domain.OrderStatus;
import com.acme.ecommerce.order.domain.PaymentMethod;
import com.acme.ecommerce.order.domain.ShippingMethod;
import com.acme.ecommerce.order.payment.PaymentStrategyFactory;
import com.acme.ecommerce.order.repo.OrderRepository;
import com.acme.ecommerce.order.shipping.ShippingStrategyFactory;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderService(OrderRepository orderRepository, KafkaTemplate<String, String> kafkaTemplate) {
        this.orderRepository = orderRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Order create(String email, String address, PaymentMethod pm, ShippingMethod sm, List<ItemRequest> items) {
        OrderBuilder builder = new OrderBuilder()
                .forCustomer(email)
                .address(address)
                .payment(pm)
                .shipping(sm);
        for (ItemRequest i : items) {
            builder.addItem(i.sku(), i.qty(), i.price());
        }
        Order order = builder.build();
        Order saved = orderRepository.save(order);
        publish("order.created", saved.getId());
        return saved;
    }

    public Optional<Order> get(Long id) {
        return orderRepository.findById(id);
    }

    public Optional<Order> cancel(Long id) {
        return orderRepository.findById(id).map(o -> {
            o.setStatus(OrderStatus.CANCELLED);
            Order saved = orderRepository.save(o);
            publish("order.cancelled", id);
            return saved;
        });
    }

    public Optional<Order> pay(Long id, String tokenOrNonce) {
        return orderRepository.findById(id).map(o -> {
            boolean ok = PaymentStrategyFactory.get(o.getPaymentMethod()).pay(o, tokenOrNonce);
            if (ok) {
                o.setStatus(OrderStatus.PAID);
                Order saved = orderRepository.save(o);
                publish("order.paid", id);
                return saved;
            }
            return o;
        });
    }

    public Optional<Order> ship(Long id) {
        return orderRepository.findById(id).map(o -> {
            String tracking = ShippingStrategyFactory.get(o.getShippingMethod()).ship(o);
            o.setStatus(OrderStatus.SHIPPED);
            Order saved = orderRepository.save(o);
            publish("order.shipped", id + ":" + tracking);
            return saved;
        });
    }

    private void publish(String topic, Object value) {
        kafkaTemplate.send(topic, String.valueOf(value));
    }

    public record ItemRequest(String sku, int qty, BigDecimal price) {}
}


