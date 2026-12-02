package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Chip extends MenuItem{
    private String type;
    private static final BigDecimal PRICE = new BigDecimal("1.50");

    public Chip(String type) {
        super(PRICE, "Chips");
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }

    @Override
    public String toString() {
        return "Chip\n" +
                "  Type: " + type + "\n";
    }
}
