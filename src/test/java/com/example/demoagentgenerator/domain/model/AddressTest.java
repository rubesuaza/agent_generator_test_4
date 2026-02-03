package com.example.demoagentgenerator.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Address")
class AddressTest {

    @Test
    void holdsStreetCityZipCodeAndCountry() {
        Address addr = new Address("Main St 1", "New York", "10001", "USA");
        assertEquals("Main St 1", addr.getStreet());
        assertEquals("New York", addr.getCity());
        assertEquals("10001", addr.getZipCode());
        assertEquals("USA", addr.getCountry());
    }

    @Test
    void equalsByAllAttributes() {
        Address a = new Address("A", "B", "C", "D");
        Address b = new Address("A", "B", "C", "D");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}
