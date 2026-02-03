package com.example.demoagentgenerator.application.ports.in;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

/**
 * DTO for creating an order item (productId, quantity, unitPrice amount and currency).
 */
public final class OrderItemCommand {

    private final UUID productId;
    private final int quantity;
    private final BigDecimal unitPriceAmount;
    private final String unitPriceCurrency;

    public OrderItemCommand(UUID productId, int quantity, BigDecimal unitPriceAmount, String unitPriceCurrency) {
        this.productId = Objects.requireNonNull(productId, "productId");
        this.quantity = quantity;
        this.unitPriceAmount = Objects.requireNonNull(unitPriceAmount, "unitPriceAmount");
        this.unitPriceCurrency = unitPriceCurrency != null ? unitPriceCurrency : "USD";
    }

    public UUID productId() {
        return productId;
    }

    public int quantity() {
        return quantity;
    }

    public BigDecimal unitPriceAmount() {
        return unitPriceAmount;
    }

    public String unitPriceCurrency() {
        return unitPriceCurrency;
    }
}
