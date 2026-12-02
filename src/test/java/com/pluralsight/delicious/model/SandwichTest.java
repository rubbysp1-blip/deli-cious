package com.pluralsight.delicious.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SandwichTest {

    @org.junit.jupiter.api.Test
    void toppingPrice_shouldReturnMeatPrice() {
        Topping topping = new Topping(true, "roast beef");
        List<Topping> toppings = new ArrayList<>();
        toppings.add(topping);

        Sandwich sandwich = new Sandwich( 2, 4, toppings, 1, 1);

        assertEquals(new BigDecimal("1.00"),sandwich.toppingPrice());
    }

    @Test
    void toppingPrice_shouldReturnCheesePrice() {
        Topping topping = new Topping(true, "american");
        List<Topping> toppings = new ArrayList<>();
        toppings.add(topping);

        Sandwich sandwich = new Sandwich(2, 4, toppings, 1, 1);

        assertEquals(new BigDecimal("0.75"),sandwich.toppingPrice());
    }

    @Test
    void toppingPrice_shouldReturnAllToppingPrice() {
        Topping topping = new Topping(true, "american");
        Topping topping2 = new Topping(true, "ham");
        List<Topping> toppings = new ArrayList<>();
        toppings.add(topping);
        toppings.add(topping2);

        Sandwich sandwich = new Sandwich(2, 4, toppings, 1, 1);

        assertEquals(new BigDecimal("1.75"),sandwich.toppingPrice());
    }

    @Test
    void getPrice_shouldReturnSandwichTotalPrice() {
        Topping topping = new Topping(true, "american");
        Topping topping2 = new Topping(true, "ham");
        List<Topping> toppings = new ArrayList<>();
        toppings.add(topping);
        toppings.add(topping2);

        Sandwich sandwich = new Sandwich(2, 4, toppings, 1, 1);

        assertEquals(new BigDecimal("7.25"),sandwich.getPrice());
    }
}