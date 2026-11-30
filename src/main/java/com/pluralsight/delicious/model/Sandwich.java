package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends MenuItem{
    private String bread;
    private String size;
    private List<Sandwich> topping;
    private boolean haveItTosted;
    private final BigDecimal FOURINCHBREAD = new BigDecimal("5.50");
    private final BigDecimal EIGHTINCHBREAD = new BigDecimal("8.00");
    private final BigDecimal TWELVEINCHBREAD = new BigDecimal("8.50");


    public Sandwich(BigDecimal price, String description, String bread, String size, List<Sandwich> topping, boolean haveItTosted) {
        super(price, description);
        this.bread = bread;
        this.size = size;
        this.topping = topping;
        this.haveItTosted = haveItTosted;
    }

    public void price(int size, List<Sandwich> topping, boolean haveItTosted){
        BigDecimal sandwichPrice = BigDecimal.ZERO;
        switch (size){
            case 4-> sandwichPrice = sandwichPrice.add(FOURINCHBREAD);
            case 8-> sandwichPrice = sandwichPrice.add(EIGHTINCHBREAD);
            case 12-> sandwichPrice = sandwichPrice.add(TWELVEINCHBREAD);
        }


    }

    @Override
    public BigDecimal getPrice(){
        return BigDecimal.ONE;
    }
}
