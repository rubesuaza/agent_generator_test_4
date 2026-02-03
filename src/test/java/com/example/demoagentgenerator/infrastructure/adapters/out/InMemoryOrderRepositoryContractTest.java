package com.example.demoagentgenerator.infrastructure.adapters.out;

import com.example.demoagentgenerator.application.ports.out.OrderRepository;
import com.example.demoagentgenerator.domain.model.Money;
import com.example.demoagentgenerator.domain.model.Order;
import com.example.demoagentgenerator.domain.model.OrderId;
import com.example.demoagentgenerator.domain.model.OrderItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Contract tests for any OrderRepository implementation (e.g. InMemory, JPA).
 */
@DisplayName("OrderRepository contract")
class InMemoryOrderRepositoryContractTest {

    private OrderRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryOrderRepository();
    }

    @Test
    void save_persists_order_and_findById_returns_it() {
        Order order = createSampleOrder();
        Order saved = repository.save(order);

        assertThat(saved).isSameAs(order);
        Optional<Order> found = repository.findById(order.getId());
        assertThat(found).isPresent().contains(order);
    }

    @Test
    void findById_returns_empty_when_order_does_not_exist() {
        Optional<Order> found = repository.findById(OrderId.random());
        assertThat(found).isEmpty();
    }

    @Test
    void save_updates_existing_order_by_id() {
        Order order = createSampleOrder();
        repository.save(order);
        order.markAsPaid();
        Order updated = repository.save(order);

        Optional<Order> found = repository.findById(order.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getStatus()).isEqualTo(com.example.demoagentgenerator.domain.model.OrderStatus.PAID);
    }

    private static Order createSampleOrder() {
        OrderId id = OrderId.random();
        UUID customerId = UUID.randomUUID();
        OrderItem item = new OrderItem(
            UUID.randomUUID(),
            2,
            new Money(new BigDecimal("15.00"), "USD"));
        return new Order(id, customerId, List.of(item));
    }
}
