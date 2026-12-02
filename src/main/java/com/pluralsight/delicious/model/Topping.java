package com.pluralsight.delicious.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Topping {
    private String name;
    //private boolean premium;
    private String category;
    private String[] meats = {"steak", "ham", "salami", "roast beef", "chicken", "bacon"};
    private String[] cheeses = {"american", "provolone", "cheddar", "swiss"};
    private String[] regular = {"lettuce", "peppers", "onions", "tomatoes", "jalapeños", "cucumbers", "pickles", "guacamole", "mushrooms"};
//    public Topping(boolean premium, String name) {
//        this.premium = premium;
//        this.name = name;
//    }

    public Topping(String name) {
        this.name = name;
    }

    public Topping() {
    }

//    public boolean isPremium(){
//        return premium;
//    }

    public String getName() {
        return name;
    }

    public String returnMeatToppingName(int prompt){
        String toppingName = "";
        if(prompt == 1){
            return toppingName = meats[0];
        }else if(prompt == 2){
            return toppingName = meats[1];
        } else if(prompt == 3){
            return toppingName = meats[2];
        } else if(prompt == 4){
            return toppingName = meats[3];
        } else if(prompt == 5){
            return toppingName = meats[4];
        }else{
            return toppingName = meats[5];
        }
    }

    public String returnCheeseToppingName(int prompt){
        String toppingName = "";
        if(prompt == 1){
            return toppingName = cheeses[0];
        }else if(prompt == 2){
            return toppingName = cheeses[1];
        } else if(prompt == 3){
            return toppingName = cheeses[2];
        } else{
            return toppingName = cheeses[3];
        }
    }

    public String returnRegularToppingName(int prompt){
        String toppingName = "";
        switch (prompt){
            case 1-> { toppingName = regular[0];}
            case 2-> { toppingName = regular[1];}
            case 3-> { toppingName = regular[2];}
            case 4-> { toppingName = regular[3];}
            case 5-> { toppingName = regular[4];}
            case 6-> { toppingName = regular[5];}
            case 7-> { toppingName = regular[6];}
            case 8-> { toppingName = regular[7];}
            case 9-> { toppingName = regular[8];}
        }
        return toppingName;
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

    @Override
    public String toString() {
        return name;
    }
}
