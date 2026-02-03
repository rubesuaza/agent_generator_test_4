package com.example.demoagentgenerator.application.services;

import com.example.demoagentgenerator.application.ports.in.OrderItemCommand;
import com.example.demoagentgenerator.application.ports.in.OrderUseCase;
import com.example.demoagentgenerator.application.ports.out.OrderRepository;
import com.example.demoagentgenerator.domain.exception.DomainException;
import com.example.demoagentgenerator.domain.model.Money;
import com.example.demoagentgenerator.domain.model.Order;
import com.example.demoagentgenerator.domain.model.OrderId;
import com.example.demoagentgenerator.domain.model.OrderItem;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Application service implementing order use cases. Depends only on ports (interfaces).
 */
@Service
public class OrderApplicationService implements OrderUseCase {

    private final OrderRepository orderRepository;

    public OrderApplicationService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(UUID customerId, List<OrderItemCommand> items) {
        List<OrderItem> domainItems = items.stream()
            .map(cmd -> new OrderItem(
                cmd.productId(),
                cmd.quantity(),
                new Money(cmd.unitPriceAmount(), cmd.unitPriceCurrency() != null ? cmd.unitPriceCurrency() : "USD")))
            .collect(Collectors.toList());
        Order order = new Order(OrderId.random(), customerId, domainItems);
        return orderRepository.save(order);
    }

    @Override
    public Order getOrder(OrderId orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new DomainException("Order not found: " + orderId.getValue()));
    }

    @Override
    public Order markAsPaid(OrderId orderId) {
        Order order = getOrder(orderId);
        order.markAsPaid();
        return orderRepository.save(order);
    }

    @Override
    public Order markAsShipped(OrderId orderId) {
        Order order = getOrder(orderId);
        order.markAsShipped();
        return orderRepository.save(order);
    }

    @Override
    public Order cancel(OrderId orderId) {
        Order order = getOrder(orderId);
        order.cancel();
        return orderRepository.save(order);
    }
}
