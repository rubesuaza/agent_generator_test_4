package com.example.demoagentgenerator.domain.model;

import com.example.demoagentgenerator.domain.exception.CurrencyMismatchException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Money")
class MoneyTest {

    private static final String USD = "USD";
    private static final String EUR = "EUR";

    @Nested
    @DisplayName("creation")
    class Creation {
        @Test
        void createsWithAmountAndDefaultCurrencyUsd() {
            Money m = new Money(new BigDecimal("10.00"));
            assertEquals(new BigDecimal("10.00"), m.getAmount());
            assertEquals(USD, m.getCurrency());
        }

        @Test
        void createsWithAmountAndExplicitCurrency() {
            Money m = new Money(new BigDecimal("5.50"), EUR);
            assertEquals(new BigDecimal("5.50"), m.getAmount());
            assertEquals(EUR, m.getCurrency());
        }
    }

    @Nested
    @DisplayName("currency consistency")
    class CurrencyConsistency {
        @Test
        void addWithDifferentCurrencyThrowsCurrencyMismatchException() {
            Money usd = new Money(new BigDecimal("10.00"), USD);
            Money eur = new Money(new BigDecimal("5.00"), EUR);
            assertThrows(CurrencyMismatchException.class, () -> usd.add(eur));
        }

        @Test
        void subtractWithDifferentCurrencyThrowsCurrencyMismatchException() {
            Money usd = new Money(new BigDecimal("10.00"), USD);
            Money eur = new Money(new BigDecimal("5.00"), EUR);
            assertThrows(CurrencyMismatchException.class, () -> usd.subtract(eur));
        }
    }

    @Nested
    @DisplayName("addition")
    class Addition {
        @Test
        void addsSameCurrency() {
            Money a = new Money(new BigDecimal("10.00"), USD);
            Money b = new Money(new BigDecimal("5.50"), USD);
            Money sum = a.add(b);
            assertEquals(new BigDecimal("15.50"), sum.getAmount());
            assertEquals(USD, sum.getCurrency());
        }
    }

    @Nested
    @DisplayName("subtraction")
    class Subtraction {
        @Test
        void subtractsSameCurrency() {
            Money a = new Money(new BigDecimal("10.00"), USD);
            Money b = new Money(new BigDecimal("3.00"), USD);
            Money result = a.subtract(b);
            assertEquals(new BigDecimal("7.00"), result.getAmount());
            assertEquals(USD, result.getCurrency());
        }
    }

    @Nested
    @DisplayName("multiplication")
    class Multiplication {
        @Test
        void multipliesByScalar() {
            Money m = new Money(new BigDecimal("10.00"), USD);
            Money result = m.multiply(3);
            assertEquals(new BigDecimal("30.00"), result.getAmount());
            assertEquals(USD, result.getCurrency());
        }
    }
}
