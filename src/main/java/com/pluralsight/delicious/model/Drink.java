package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Drink extends MenuItem{
    private String size;
    private String flavor;
    private final BigDecimal SMALL = new BigDecimal("2.00");
    private final BigDecimal MEDIUM = new BigDecimal("2.50");
    private final BigDecimal LARGE = new BigDecimal("3.00");
    private final String SIZESMALL = "Small";
    private final String SIZEMEDIUM = "Medium";
    private final String SIZELARGE = "Large";

    public Drink(BigDecimal price, String description, String size, String flavor) {
        super(price, description);
        this.size = size;
        this.flavor = flavor;
    }

    public Drink(String size, String flavor) {
        super("Drink");
        this.size = size;
        this.flavor = flavor;

    }

    public String getSize(String size) {
        if(size.equalsIgnoreCase("small")){
            return SIZESMALL;
        } else if (size.equalsIgnoreCase("medium")) {
            return SIZEMEDIUM;
        }else{
            return SIZELARGE;
        }
    }

    public String getFlavor() {
        return flavor;
    }

//    public BigDecimal drinkPrice(){
//        if(size.equalsIgnoreCase("small")){
//            return SMALL;
//        }else if(size.equalsIgnoreCase("medium")){
//            return MEDIUM;
//        }else{
//            return LARGE;
//        }
//    }

    @Override
    public BigDecimal getPrice() {
        if(size.equalsIgnoreCase("small")){
            return SMALL;
        }else if(size.equalsIgnoreCase("medium")){
            return MEDIUM;
        }else{
            return LARGE;
        }
    }

    @Override
    public String toString() {
        return "Drink\n" +
                "  Size: " + getSize(size) + "\n" +
                "  Flavor: " + getFlavor() + "\n";
    }
}
