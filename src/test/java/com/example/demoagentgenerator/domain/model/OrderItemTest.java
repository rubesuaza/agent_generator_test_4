package com.example.demoagentgenerator.domain.model;

import com.example.demoagentgenerator.domain.exception.InvalidItemException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("OrderItem")
class OrderItemTest {

    private static final UUID PRODUCT_ID = UUID.randomUUID();
    private static final Money VALID_UNIT_PRICE = new Money(new BigDecimal("5.00"));

    @Nested
    @DisplayName("creation")
    class Creation {
        @Test
        void createsWithPositiveQuantityAndNonNegativePrice() {
            OrderItem item = new OrderItem(PRODUCT_ID, 2, VALID_UNIT_PRICE);
            assertEquals(PRODUCT_ID, item.getProductId());
            assertEquals(2, item.getQuantity());
            assertEquals(VALID_UNIT_PRICE, item.getUnitPrice());
        }

        @Test
        void quantityZeroThrowsInvalidItemException() {
            assertThrows(InvalidItemException.class,
                () -> new OrderItem(PRODUCT_ID, 0, VALID_UNIT_PRICE));
        }

        @Test
        void quantityNegativeThrowsInvalidItemException() {
            assertThrows(InvalidItemException.class,
                () -> new OrderItem(PRODUCT_ID, -1, VALID_UNIT_PRICE));
        }

        @Test
        void negativeUnitPriceThrowsInvalidItemException() {
            Money negative = new Money(new BigDecimal("-1.00"));
            assertThrows(InvalidItemException.class,
                () -> new OrderItem(PRODUCT_ID, 1, negative));
        }

        @Test
        void zeroUnitPriceIsAllowed() {
            Money zero = new Money(BigDecimal.ZERO);
            OrderItem item = new OrderItem(PRODUCT_ID, 1, zero);
            assertEquals(zero, item.getUnitPrice());
        }
    }

    @Nested
    @DisplayName("line total")
    class LineTotal {
        @Test
        void lineTotalIsUnitPriceTimesQuantity() {
            OrderItem item = new OrderItem(PRODUCT_ID, 3, new Money(new BigDecimal("10.00")));
            Money lineTotal = item.getLineTotal();
            assertEquals(new BigDecimal("30.00"), lineTotal.getAmount());
        }
    }
}
