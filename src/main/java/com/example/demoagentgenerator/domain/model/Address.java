package com.example.demoagentgenerator.domain.model;

import java.util.Objects;

/**
 * Immutable value object for a physical address.
 */
public final class Address {

    private final String street;
    private final String city;
    private final String zipCode;
    private final String country;

    public Address(String street, String city, String zipCode, String country) {
        this.street = Objects.requireNonNull(street, "street");
        this.city = Objects.requireNonNull(city, "city");
        this.zipCode = Objects.requireNonNull(zipCode, "zipCode");
        this.country = Objects.requireNonNull(country, "country");
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(street, address.street)
            && Objects.equals(city, address.city)
            && Objects.equals(zipCode, address.zipCode)
            && Objects.equals(country, address.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(street, city, zipCode, country);
    }
}
