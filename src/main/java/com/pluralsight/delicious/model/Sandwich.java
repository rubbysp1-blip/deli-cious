package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends MenuItem{
    private int bread;
    private int sauce;
    private int side;
    private int size;
    private BigDecimal sandwichPrice;
    private List<Topping> toppings;
    private List<Topping> extraToppings;
    private int haveItToasted;
    private String[] sides = {"au jus", "sauce"};
    private String[] breads = {"White", "Wheat", "Rye", "Wrap"};
    private String[] sauces = {"Mayo", "Mustard", "Ketchup", "Italian", "Thousand Island", "Vinaigrette"};
    private final BigDecimal FOURINCHBREAD = new BigDecimal("5.50");
    private final BigDecimal EIGHTINCHBREAD = new BigDecimal("7.00");
    private final BigDecimal TWELVEINCHBREAD = new BigDecimal("8.50");
    private final BigDecimal REGULARTOPPINGCHARGE = BigDecimal.ZERO;


    public Sandwich(BigDecimal price, String description, int bread, int size, List<Topping> topping, int haveItToasted) {
        super(price, description);
        this.bread = bread;
        this.size = size;
        this.toppings = topping;
        this.haveItToasted = haveItToasted;
    }

    public Sandwich(int bread, int size, List<Topping> topping, List<Topping> extraToppings, int sauce, int side, int haveItToasted) {
        super("Sandwich");
        this.bread = bread;
        this.size = size;
        this.toppings = topping;
        this.extraToppings = extraToppings;
        this.sauce = sauce;
        this.side = side;
        this.haveItToasted = haveItToasted;
    }

    public Sandwich() {
        super("Sandwich");
    }



    public BigDecimal toppingPrice(){
        BigDecimal toppingPrice = BigDecimal.ZERO;
        for(Topping topping : toppings){
            //if(topping.isPremium()){
                if(size == 4 && topping.returnToppingCategory().equalsIgnoreCase("meat")){
                    toppingPrice = toppingPrice.add(new BigDecimal("1.00"));
                }else if(size == 4 && topping.returnToppingCategory().equalsIgnoreCase("cheese")){
                    toppingPrice = toppingPrice.add(new BigDecimal("0.75"));
                }else if(size == 4 && topping.returnToppingCategory().equalsIgnoreCase("regular")){
                    toppingPrice = toppingPrice.add(REGULARTOPPINGCHARGE);
                }

                if(size == 8 && topping.returnToppingCategory().equalsIgnoreCase("meat")){
                    toppingPrice = toppingPrice.add(new BigDecimal("2.00"));
                }else if(size == 8 && topping.returnToppingCategory().equalsIgnoreCase("cheese")){
                    toppingPrice = toppingPrice.add(new BigDecimal("1.50"));
                }else if(size == 8 && topping.returnToppingCategory().equalsIgnoreCase("regular")){
                    toppingPrice = toppingPrice.add(REGULARTOPPINGCHARGE);
                }

                if(size == 12 && topping.returnToppingCategory().equalsIgnoreCase("meat")){
                    toppingPrice = toppingPrice.add(new BigDecimal("3.00"));
                }else if(size == 12 && topping.returnToppingCategory().equalsIgnoreCase("cheese")){
                    toppingPrice = toppingPrice.add(new BigDecimal("2.25"));
                }else if(size == 12 && topping.returnToppingCategory().equalsIgnoreCase("regular")){
                    toppingPrice = toppingPrice.add(REGULARTOPPINGCHARGE);
                }
            //}
        }
        return toppingPrice;
    }

    public BigDecimal extraToppingPrice(){
        BigDecimal toppingPrice = BigDecimal.ZERO;
        for(Topping topping : extraToppings){
            //if(topping.isPremium()){
            if(size == 4 && topping.returnToppingCategory().equalsIgnoreCase("meat")){
                toppingPrice = toppingPrice.add(new BigDecimal("0.50"));
            }else if(size == 4 && topping.returnToppingCategory().equalsIgnoreCase("cheese")){
                toppingPrice = toppingPrice.add(new BigDecimal("0.30"));
            }else if(size == 4 && topping.returnToppingCategory().equalsIgnoreCase("regular")){
                toppingPrice = toppingPrice.add(REGULARTOPPINGCHARGE);
            }

            if(size == 8 && topping.returnToppingCategory().equalsIgnoreCase("meat")){
                toppingPrice = toppingPrice.add(new BigDecimal("1.00"));
            }else if(size == 8 && topping.returnToppingCategory().equalsIgnoreCase("cheese")){
                toppingPrice = toppingPrice.add(new BigDecimal("0.60"));
            }else if(size == 8 && topping.returnToppingCategory().equalsIgnoreCase("regular")){
                toppingPrice = toppingPrice.add(REGULARTOPPINGCHARGE);
            }

            if(size == 12 && topping.returnToppingCategory().equalsIgnoreCase("meat")){
                toppingPrice = toppingPrice.add(new BigDecimal("1.50"));
            }else if(size == 12 && topping.returnToppingCategory().equalsIgnoreCase("cheese")){
                toppingPrice = toppingPrice.add(new BigDecimal("0.90"));
            }else if(size == 12 && topping.returnToppingCategory().equalsIgnoreCase("regular")){
                toppingPrice = toppingPrice.add(REGULARTOPPINGCHARGE);
            }
            //}
        }
        return toppingPrice;
    }

    public String returnSideName(int prompt){
        String sideName = "";
        switch (prompt){
            case 1-> { sideName = sides[0];}
            case 2-> { sideName = sides[1];}
        }
        return sideName;
    }

    public String getBreadName(){
        String breadName = "";
        switch (bread){
            case 1-> { breadName = breads[0];}
            case 2-> { breadName = breads[1];}
            case 3-> { breadName = breads[2];}
            case 4-> { breadName = breads[3];}
        }
        return breadName;
    }

    public Boolean haveItToasted(){
        boolean toasted = false;
        if (haveItToasted == 1) {
            toasted = true;
        }
        return toasted;
    }

    public int getBread() {
        return bread;
    }

    public String getSauce() {
        String sauceName = "";
        switch (sauce){
            case 1-> { sauceName = sauces[0];}
            case 2-> { sauceName = sauces[1];}
            case 3-> { sauceName = sauces[2];}
            case 4-> { sauceName = sauces[3];}
            case 5-> { sauceName = sauces[4];}
            case 6-> { sauceName = sauces[5];}
        }
        return sauceName;

    }

    public String getSideName  () {
        String sideName = null;
        switch (side){
            case 1-> { sideName = sides[0];}
            case 2-> { sideName = sides[1];}
        }
        return sideName;

    }

//    public void setSauce(String side) {
//        this.side = side;
//    }

//    public String getSide() {
//        return side;
//    }

//    public void setSide(String side) {
//        this.side = side;
//    }
    public String isToasted(){
        String toast = "No";
        if(haveItToasted().equals(true)){
            toast = "Yes";
        }
        return toast;

//        String toast = "";
//        switch (haveItToasted){
//            case 1-> toast = "Toasted";
//            case 2-> toast = "Not Toasted";
//        }
//        return toast;
    }

    public BigDecimal setSandwichPrice(){
        sandwichPrice = BigDecimal.ZERO;
        switch (size){
            case 4-> sandwichPrice = FOURINCHBREAD;
            case 8-> sandwichPrice = EIGHTINCHBREAD;
            case 12-> sandwichPrice = TWELVEINCHBREAD;
        }
        return sandwichPrice;
    }

//    public int isHaveItToasted() {
//        return haveItToasted;
//    }

    @Override
    public BigDecimal getPrice(){
        BigDecimal sandwichTotalPrice = BigDecimal.ZERO;
        sandwichTotalPrice = sandwichTotalPrice.add(toppingPrice()).add(extraToppingPrice()).add(setSandwichPrice());
        return sandwichTotalPrice;
    }

    @Override
    public String getDescription(){
        return null;
    }

//    @Override
//    public String toString() {
//        return "Sandwich|" +
//                " bread: " + getBreadName() + '\'' +
//                " toppings: " + toppings +
//                " sauce: " + getSauce() + '\'' +
//                " side: " + side + '\'' +
//                " size: " + size + "\"";
//    }

    @Override
    public String toString() {
        String result = //"================================\n" +
//                "          ORDER DETAILS\n" +
//                "================================\n\n" +
                "Sandwich\n" +
                "  Bread: " + getBreadName() + "\n" +
                "  Size: " + size + "\"" + "\n" +
                "  Toppings:\n";

        for (Topping topping : toppings) {
            result += "    - " + topping.getName() + "\n";
        }
        for (Topping extra : extraToppings) {
            result += "    - Extra " + extra.getName() + "\n";
        }
        result += "  Sauce: " + getSauce() + "\n" +
                "  Side: " + (getSideName() == null ? "None" : getSideName()) + "\n" +
                "  Toasted: " + isToasted() + "\n"; //+
//                "--------------------------------\n" +
//                String.format("Total: %22s%n", "$" + price) +
//                "================================";

        return result;
    }
}
