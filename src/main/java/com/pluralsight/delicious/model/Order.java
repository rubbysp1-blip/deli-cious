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

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    public void clearOrderList(){
        menuItems.clear();
    }

    public String orderItems(){
        if(!menuItems.isEmpty()) {
            String result = "";
            for(MenuItem menuItem : menuItems){
                result += menuItem + " " +
                        String.format("Price: %22s%n", "$" + menuItem.getPrice());
            }
            return result;
        }else{
            return " No Items Added To This Order :) ";
        }
    }




}
