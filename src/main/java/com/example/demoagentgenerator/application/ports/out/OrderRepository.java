package com.example.demoagentgenerator.application.ports.out;

import com.example.demoagentgenerator.domain.model.Order;
import com.example.demoagentgenerator.domain.model.OrderId;

import java.util.Optional;

/**
 * Output port for order persistence.
 */
public interface OrderRepository {

    Order save(Order order);

    Optional<Order> findById(OrderId orderId);
}
