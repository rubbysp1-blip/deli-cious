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
        List<Topping> toppings = new ArrayList<>();
        List<Topping> extraTopping = new ArrayList<>();
        Sandwich sandwichOrder = new Sandwich(2, 4, toppings, extraTopping,1, 1,1);
        Topping topping = new Topping("american");
        Topping topping2 = new Topping("ham");

        toppings.add(topping);
        toppings.add(topping2);


        assertEquals("sauce", sandwichOrder.returnSideName(2));
    }

    @Test
    void returnHaveItToasted_shouldReturnToasted() {
        List<Topping> toppings = new ArrayList<>();
        List<Topping> extraTopping = new ArrayList<>();
        Sandwich sandwichOrder = new Sandwich(2, 4, toppings, extraTopping,1,1, 1);
        Topping topping = new Topping("american");
        Topping topping2 = new Topping("ham");

        toppings.add(topping);
        toppings.add(topping2);


        assertEquals(true, sandwichOrder.haveItToasted());
    }

}