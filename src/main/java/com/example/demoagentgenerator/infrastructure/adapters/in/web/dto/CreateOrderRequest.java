package com.example.demoagentgenerator.infrastructure.adapters.in.web.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * Request body for creating an order.
 */
public final class CreateOrderRequest {

    private final UUID customerId;
    private final List<OrderItemRequest> items;

    @JsonCreator
    public CreateOrderRequest(
        @JsonProperty("customerId") UUID customerId,
        @JsonProperty("items") List<OrderItemRequest> items) {
        this.customerId = customerId;
        this.items = items != null ? List.copyOf(items) : List.of();
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public List<OrderItemRequest> getItems() {
        return items;
    }

    public static final class OrderItemRequest {
        private final UUID productId;
        private final int quantity;
        private final BigDecimal unitPriceAmount;
        private final String unitPriceCurrency;

        @JsonCreator
        public OrderItemRequest(
            @JsonProperty("productId") UUID productId,
            @JsonProperty("quantity") int quantity,
            @JsonProperty("unitPriceAmount") BigDecimal unitPriceAmount,
            @JsonProperty("unitPriceCurrency") String unitPriceCurrency) {
            this.productId = productId;
            this.quantity = quantity;
            this.unitPriceAmount = unitPriceAmount;
            this.unitPriceCurrency = unitPriceCurrency != null && !unitPriceCurrency.isBlank() ? unitPriceCurrency : "USD";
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
    }
}
