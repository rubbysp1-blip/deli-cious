package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.model.Sandwich;
import com.pluralsight.delicious.model.Topping;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserInterfaceTest {

    @Test
    void addSandwich_shouldReturnSandwich() {
        Topping topping = new Topping(true, "american");
        Topping topping2 = new Topping(true, "ham");
        List<Topping> toppings = new ArrayList<>();
        toppings.add(topping);
        toppings.add(topping2);
        Sandwich sandwichOrder = new Sandwich(2, 4, toppings, true);

        assertEquals("Wheat", sandwichOrder.returnBreadName());
    }
}