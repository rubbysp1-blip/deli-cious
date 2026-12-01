package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class MenuItem {
    private BigDecimal price;
    private String description;


    public MenuItem(BigDecimal price, String description) {
        this.price = price;
        this.description = description;
    }

    public MenuItem(String description) {
        this.description = description;
    }

    public BigDecimal getPrice(){
        return price;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "MenuItem{" +
                "price=" + price +
                ", description='" + description + '\'' +
                '}';
    }
}