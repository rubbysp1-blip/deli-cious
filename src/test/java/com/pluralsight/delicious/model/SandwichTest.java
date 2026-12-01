package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SandwichTest {

    @org.junit.jupiter.api.Test
    void toppingPrice() {
        Topping topping = new Topping(true, "ham");
        List<Topping> toppings = new ArrayList<>();
        toppings.add(topping);

        Sandwich sandwich = new Sandwich("Sandwich", "Wheat", 4, toppings, true);

        assertEquals(BigDecimal.ONE,sandwich.toppingPrice());
    }
}