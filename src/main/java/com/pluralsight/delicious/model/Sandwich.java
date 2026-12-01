package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends MenuItem{
    private String bread;
    private String sauce;
    private String side;
    private int size;
    private List<Topping> toppings;
    private boolean haveItToasted;
    private final BigDecimal FOURINCHBREAD = new BigDecimal("5.50");
    private final BigDecimal EIGHTINCHBREAD = new BigDecimal("7.00");
    private final BigDecimal TWELVEINCHBREAD = new BigDecimal("8.50");
    private final BigDecimal REGULARTOPPINGCHARGE = BigDecimal.ZERO;


    public Sandwich(BigDecimal price, String description, String bread, int size, List<Topping> topping, boolean haveItToasted) {
        super(price, description);
        this.bread = bread;
        this.size = size;
        this.toppings = topping;
        this.haveItToasted = haveItToasted;
    }

    public Sandwich(String description, String bread, int size, List<Topping> topping, boolean haveItToasted) {
        super(description);
        this.bread = bread;
        this.size = size;
        this.toppings = topping;
        this.haveItToasted = haveItToasted;
    }

    public BigDecimal sandwichPrice(int size){
        BigDecimal sandwichPrice = BigDecimal.ZERO;
        switch (size){
            case 4-> sandwichPrice = FOURINCHBREAD;
            case 8-> sandwichPrice = EIGHTINCHBREAD;
            case 12-> sandwichPrice = TWELVEINCHBREAD;
        }
        return sandwichPrice;
    }

    public BigDecimal toppingPrice(){
        BigDecimal toppingPrice = BigDecimal.ZERO;
        for(Topping topping : toppings){
            if(topping.isPremium()){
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
            }
        }
        return toppingPrice;
    }

    public String getBread() {
        return bread;
    }

    public boolean isHaveItToasted() {
        return haveItToasted;
    }

    @Override
    public BigDecimal getPrice(){

        return BigDecimal.ONE;
    }

    @Override
    public String getDescription(){
        return null;
    }
}
