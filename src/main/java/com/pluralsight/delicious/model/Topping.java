package com.pluralsight.delicious.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Topping {
    private String name;
    private boolean premium;
    private String category;
    private String[] meats = {"steak", "ham", "salami", "roast beef", "chicken", "bacon"};
    private String[] cheeses = {"american", "provolone", "cheddar", "swiss"};

    public Topping(boolean premium, String name) {
        this.premium = premium;
        this.name = name;
    }

    public boolean isPremium(){
        return premium;
    }

    public String getName() {
        return name;
    }

    public String returnToppingCategory(){
        if(Arrays.asList(meats).contains(name.toLowerCase().trim())){
            return category = "Meat";
        }else if(Arrays.asList(cheeses).contains(name)){
            return category = "Cheese";
        }else{
            return category = "Regular";
        }

    }
}
