package com.example.demoagentgenerator.application.ports.in;

import com.example.demoagentgenerator.domain.model.Order;
import com.example.demoagentgenerator.domain.model.OrderId;

import java.util.List;
import java.util.UUID;

/**
 * Input port for order use cases.
 */
public interface OrderUseCase {

    Order createOrder(UUID customerId, List<OrderItemCommand> items);

    Order getOrder(OrderId orderId);

    Order markAsPaid(OrderId orderId);

    Order markAsShipped(OrderId orderId);

    Order cancel(OrderId orderId);
}
