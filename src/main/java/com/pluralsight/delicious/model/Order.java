package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> menuItems;

    public Order(){
        menuItems = new ArrayList<>();
    }

    public void addMenuItem(MenuItem menuItem){
        menuItems.add(menuItem);
    }

    public BigDecimal getTotalPrice(){
        BigDecimal totalPrice = BigDecimal.ZERO;

        for(MenuItem menuItem : menuItems){
            totalPrice = totalPrice.add(menuItem.getPrice());
        }
        return totalPrice;
    }

    public void orderItems(){
        if(!menuItems.isEmpty()) {
            for(MenuItem menuItem : menuItems){
                System.out.println(menuItem + " " +
                        String.format("Price: %22s%n", "$" + menuItem.getPrice()));

            }
        }else{
            System.out.println(" No Items Added To This Order :) ");
        }
    }
}
