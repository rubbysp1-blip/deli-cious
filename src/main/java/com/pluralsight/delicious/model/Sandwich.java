package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends MenuItem{
    private String bread;
    private int size;
    private List<Topping> topping;
    private boolean haveItToasted;
    private final BigDecimal FOURINCHBREAD = new BigDecimal("5.50");
    private final BigDecimal EIGHTINCHBREAD = new BigDecimal("7.00");
    private final BigDecimal TWELVEINCHBREAD = new BigDecimal("8.50");


    public Sandwich(BigDecimal price, String description, String bread, int size, List<Topping> topping, boolean haveItToasted) {
        super(price, description);
        this.bread = bread;
        this.size = size;
        this.topping = topping;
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

    public BigDecimal toppingPrice(List<Topping> toppings, int size){
        BigDecimal toppingPrice = BigDecimal.ZERO;
        for(Topping topping : toppings){
            if(topping.isPremium()){
                if(size == 4){

                }
            }
        }
        return toppingPrice;
    }

    @Override
    public BigDecimal getPrice(){

        return BigDecimal.ONE;
    }
}
