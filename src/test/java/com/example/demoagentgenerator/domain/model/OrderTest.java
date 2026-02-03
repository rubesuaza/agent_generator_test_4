package com.example.demoagentgenerator.domain.model;

import com.example.demoagentgenerator.domain.exception.InvalidOrderStateException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Order")
class OrderTest {

    private static final OrderId ORDER_ID = OrderId.random();
    private static final UUID CUSTOMER_ID = UUID.randomUUID();
    private static final Money TEN_USD = new Money(new BigDecimal("10.00"));
    private static final Money FIVE_USD = new Money(new BigDecimal("5.00"));

    private static OrderItem item(Money unitPrice, int qty) {
        return new OrderItem(UUID.randomUUID(), qty, unitPrice);
    }

    @Nested
    @DisplayName("creation")
    class Creation {
        @Test
        void createsWithAtLeastOneItemAndCalculatesTotal() {
            List<OrderItem> items = List.of(item(TEN_USD, 2)); // 20 USD
            Order order = new Order(ORDER_ID, CUSTOMER_ID, items);
            assertEquals(ORDER_ID, order.getId());
            assertEquals(OrderStatus.PENDING, order.getStatus());
            assertEquals(1, order.getItems().size());
            assertEquals(new BigDecimal("20.00"), order.getTotalAmount().getAmount());
        }

        @Test
        void emptyItemsThrowsDomainException() {
            assertThrows(Exception.class,
                () -> new Order(ORDER_ID, CUSTOMER_ID, Collections.emptyList()));
        }

        @Test
        void totalAmountIsSumOfLineTotals() {
            List<OrderItem> items = List.of(
                item(TEN_USD, 2),   // 20
                item(FIVE_USD, 3)  // 15
            );
            Order order = new Order(ORDER_ID, CUSTOMER_ID, items);
            assertEquals(new BigDecimal("35.00"), order.getTotalAmount().getAmount());
        }
    }

    @Nested
    @DisplayName("minimum order value")
    class MinimumOrderValue {
        @Test
        void cannotMarkAsPaidWhenTotalLessThanTenUsd() {
            List<OrderItem> items = List.of(item(FIVE_USD, 1)); // 5 USD
            Order order = new Order(ORDER_ID, CUSTOMER_ID, items);
            assertThrows(InvalidOrderStateException.class, order::markAsPaid);
        }

        @Test
        void canMarkAsPaidWhenTotalAtLeastTenUsd() {
            List<OrderItem> items = List.of(item(TEN_USD, 1)); // 10 USD
            Order order = new Order(ORDER_ID, CUSTOMER_ID, items);
            order.markAsPaid();
            assertEquals(OrderStatus.PAID, order.getStatus());
        }
    }

    @Nested
    @DisplayName("state transitions")
    class StateTransitions {
        @Test
        void canCancelWhenPending() {
            Order order = new Order(ORDER_ID, CUSTOMER_ID, List.of(item(TEN_USD, 1)));
            order.cancel();
            assertEquals(OrderStatus.CANCELLED, order.getStatus());
        }

        @Test
        void canCancelWhenPaid() {
            Order order = new Order(ORDER_ID, CUSTOMER_ID, List.of(item(TEN_USD, 1)));
            order.markAsPaid();
            order.cancel();
            assertEquals(OrderStatus.CANCELLED, order.getStatus());
        }

        @Test
        void cannotCancelWhenShipped() {
            Order order = new Order(ORDER_ID, CUSTOMER_ID, List.of(item(TEN_USD, 1)));
            order.markAsPaid();
            order.markAsShipped();
            assertThrows(InvalidOrderStateException.class, order::cancel);
        }

        @Test
        void canShipOnlyWhenPaid() {
            Order order = new Order(ORDER_ID, CUSTOMER_ID, List.of(item(TEN_USD, 1)));
            assertThrows(InvalidOrderStateException.class, order::markAsShipped);
            order.markAsPaid();
            order.markAsShipped();
            assertEquals(OrderStatus.SHIPPED, order.getStatus());
        }
    }
}
