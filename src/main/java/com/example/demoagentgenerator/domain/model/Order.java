package com.example.demoagentgenerator.domain.model;

import com.example.demoagentgenerator.domain.exception.DomainException;
import com.example.demoagentgenerator.domain.exception.InvalidOrderStateException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Aggregate root for the order lifecycle.
 * Invariants: at least one item; total = sum(line totals); PAID only if total >= 10 USD;
 * cancel only if PENDING or PAID; ship only if PAID.
 */
public final class Order {

    private static final BigDecimal MINIMUM_PAID_AMOUNT = new BigDecimal("10.00");

    private final OrderId id;
    private final UUID customerId;
    private final LocalDateTime createdAt;
    private OrderStatus status;
    private final List<OrderItem> items;
    private final Money totalAmount;

    public Order(OrderId id, UUID customerId, List<OrderItem> items) {
        this.id = Objects.requireNonNull(id, "id");
        this.customerId = Objects.requireNonNull(customerId, "customerId");
        if (items == null || items.isEmpty()) {
            throw new DomainException("Order must have at least one OrderItem");
        }
        this.items = new ArrayList<>(items);
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
        this.totalAmount = computeTotal(items);
    }

    private static Money computeTotal(List<OrderItem> items) {
        return items.stream()
            .map(OrderItem::getLineTotal)
            .reduce(Money::add)
            .orElseThrow(() -> new DomainException("Order must have at least one OrderItem"));
    }

    public OrderId getId() {
        return id;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public Money getTotalAmount() {
        return totalAmount;
    }

    /** True if total meets the minimum required for payment (10.00 USD). */
    private boolean meetsMinimumPaymentAmount() {
        return totalAmount.getAmount().compareTo(MINIMUM_PAID_AMOUNT) >= 0;
    }

    /**
     * Transitions to PAID. Allowed only if total amount is at least 10.00 USD.
     */
    public void markAsPaid() {
        if (!meetsMinimumPaymentAmount()) {
            throw new InvalidOrderStateException(
                "Order total must be at least 10.00 USD to be placed (PAID). Current: " + totalAmount.getAmount());
        }
        if (status != OrderStatus.PENDING) {
            throw new InvalidOrderStateException("Can only mark as PAID when status is PENDING. Current: " + status);
        }
        this.status = OrderStatus.PAID;
    }

    /**
     * Transitions to SHIPPED. Allowed only when status is PAID.
     */
    public void markAsShipped() {
        if (status != OrderStatus.PAID) {
            throw new InvalidOrderStateException("Order can only be SHIPPED when status is PAID. Current: " + status);
        }
        this.status = OrderStatus.SHIPPED;
    }

    /** True if the order can be cancelled (PENDING or PAID). */
    private boolean isCancellable() {
        return status == OrderStatus.PENDING || status == OrderStatus.PAID;
    }

    /**
     * Transitions to CANCELLED. Allowed only when status is PENDING or PAID.
     */
    public void cancel() {
        if (!isCancellable()) {
            throw new InvalidOrderStateException(
                "Order can only be CANCELLED when PENDING or PAID. Current: " + status);
        }
        this.status = OrderStatus.CANCELLED;
    }
}
