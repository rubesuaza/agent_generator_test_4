package com.example.demoagentgenerator.infrastructure.adapters.in.web.dto;

import com.example.demoagentgenerator.domain.model.Order;
import com.example.demoagentgenerator.domain.model.OrderItem;
import com.example.demoagentgenerator.domain.model.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * REST response for an order.
 */
public final class OrderResponse {

    private final UUID id;
    private final UUID customerId;
    private final OrderStatus status;
    private final String totalAmount;
    private final String totalCurrency;
    private final LocalDateTime createdAt;
    private final List<OrderItemResponse> items;

    public OrderResponse(Order order) {
        this.id = order.getId().getValue();
        this.customerId = order.getCustomerId();
        this.status = order.getStatus();
        this.totalAmount = order.getTotalAmount().getAmount().toString();
        this.totalCurrency = order.getTotalAmount().getCurrency();
        this.createdAt = order.getCreatedAt();
        this.items = order.getItems().stream()
            .map(OrderItemResponse::new)
            .collect(Collectors.toList());
    }

    public UUID getId() {
        return id;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public String getTotalCurrency() {
        return totalCurrency;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<OrderItemResponse> getItems() {
        return items;
    }

    public static final class OrderItemResponse {
        private final UUID productId;
        private final int quantity;
        private final BigDecimal unitPriceAmount;
        private final String unitPriceCurrency;
        private final BigDecimal lineTotalAmount;

        public OrderItemResponse(OrderItem item) {
            this.productId = item.getProductId();
            this.quantity = item.getQuantity();
            this.unitPriceAmount = item.getUnitPrice().getAmount();
            this.unitPriceCurrency = item.getUnitPrice().getCurrency();
            this.lineTotalAmount = item.getLineTotal().getAmount();
        }

        public UUID getProductId() {
            return productId;
        }

        public int getQuantity() {
            return quantity;
        }

        public BigDecimal getUnitPriceAmount() {
            return unitPriceAmount;
        }

        public String getUnitPriceCurrency() {
            return unitPriceCurrency;
        }

        public BigDecimal getLineTotalAmount() {
            return lineTotalAmount;
        }
    }
}
