package com.pluralsight.delicious.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> menuItems;

    public Order(){
        menuItems = new ArrayList<>();
    }
}
