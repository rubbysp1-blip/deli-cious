package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.data.ReceiptFileManager;
import com.pluralsight.delicious.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    public Scanner input = new Scanner(System.in);
    private ReceiptFileManager receiptFileManager;

    public UserInterface() {
    }

    public void runHomeScreen(){
        System.out.println("\n Welcome to Deli-cious!!");
        while (true){

            int command = promptForInt("""                   
                    ~~~~~~~~~~~~~~~~~~~~~~~~~
                    
                     Select a Number From The
                    \t Following Options
                    -------------------------
                     1) New Order   0) Exit
                    -------------------------
                    Enter Option:\s""");

            switch (command){
                case 1-> runOrderScreen();
                case 0-> {
                    System.out.println("\nGoodbye! Thank You For Stopping By.");
                    System.exit(0);
                }
            }
        }
    }

    public void runOrderScreen(){
        Order order = new Order();
        int command;
        do {
            command = promptForInt("""
                    
                                           Order
                    ---------------------------------------------------
                      1) Add a Sandwich   2) Add a Drink   3) Add Chips
                      4) Checkout         0) Cancel Order
                    ---------------------------------------------------
                    Enter Option:\s""");

            switch (command) {
                case 1 -> addSandwich(order);
                case 2 -> addDrink(order);
                case 3 -> addChips(order);
                case 4 -> checkOut(order);
                case 0 -> {
                    System.out.println("\nOrder Was Canceled");
                    order = new Order();
                    runHomeScreen();
                }
                default -> System.out.println("Sorry Not An Option. Try Again!");
            }
            if(command >= 1 && command <= 3){
                System.out.println("""
                        
                        ================================
                                  ORDER DETAILS
                        ================================""");
                System.out.println(order.orderItems());
            }
        }while (command != 0);
    }

    public void addSandwich(Order order){
        List<Topping> toppingList = new ArrayList<>();
        List<Topping> extraTopping = new ArrayList<>();
        Topping topping = new Topping();
        int breadChoice = promptForIntMenuOption("""
                
                Select Your Bread:
                  1) White
                  2) Wheat
                  3) Rye
                  4) Wrap
                Your choice:\s""",0,4);
        int sandwichSize = promptForIntSize("""
                
                Select Sandwich Size:
                  4) 4 inch
                  8) 8 inch
                  12) 12 inch
                Your choice:\s""");
        System.out.println();
        int meatToppings;
        String extraMeat;
        do {
            String toppingName = "";
            meatToppings = promptForIntMenuOption("""
                    Add a Meat (0 when you're done):
                      1) Steak   2) Ham   3) Salami   4) Roast Beef   5) Chicken   6) Bacon
                    Your choice:\s""",0,6);
            switch (meatToppings){
                case 1,2,3,4,5,6->{
                    toppingName = topping.returnMeatToppingName(meatToppings);
                    toppingList.add(new Topping(toppingName));
                }
            }
            if(meatToppings >= 1 && meatToppings <= 6) {
                extraMeat = promptForYesNoMenuOption("Extra " + toppingName + " ? (y/n): ");
                if (extraMeat.toLowerCase().trim().equals("y")) {
                    extraTopping.add(new Topping(toppingName));
                }
            }
        }while(meatToppings != 0);
        System.out.println();
        int cheeseToppings;
        String extraCheese;
        do {
            String toppingName = "";
            cheeseToppings = promptForIntMenuOption("""
                    Add a Cheese (0 when you're done):
                      1) American   2) Provolone   3) Cheddar   4) Swiss
                    Your choice:\s""",0,4);
            switch (cheeseToppings){
                case 1,2,3,4->{
                    toppingName = topping.returnCheeseToppingName(cheeseToppings);
                    toppingList.add(new Topping(toppingName));
                }
            }
            if(cheeseToppings >= 1 && cheeseToppings <= 4) {
                extraCheese = promptForYesNoMenuOption("Extra " + toppingName + " ? (y/n): ");
                if (extraCheese.toLowerCase().trim().equals("y")) {
                    extraTopping.add(new Topping(toppingName));
                }
            }
        }while(cheeseToppings != 0);
        System.out.println();
        int regularToppings;
        do {
            regularToppings = promptForIntMenuOption("""
                    Add a Regular Topping (0 when you're done):
                      1) Lettuce   2) Peppers   3) Onions   4) Tomatoes
                      5) jalapeños 6) cucumbers 7) pickles 8) guacamole 9) mushrooms
                    Your choice:\s""",0,9);
            switch (regularToppings){
                case 1,2,3,4,5,6,7,8,9->{
                    String toppingName = topping.returnRegularToppingName(regularToppings);
                    toppingList.add(new Topping(toppingName));
                }
            }
        }while(regularToppings != 0);
        System.out.println();
        int sauceChoice = promptForIntMenuOption("""
                    Add a Sauce (0 when you're done):
                      1) Mayo   2) Mustard   3) Ketchup
                      4) Italian   5) Thousand Island   6) Vinaigrette
                    Your choice:\s""",0,6);
        System.out.println();
        int sides = promptForIntMenuOption("""
                   Add a Side (0 when you're done):
                     1) Au Jus   2) Sauce
                   Your choice:\s""",0,2);
        System.out.println();
        int toastingOption = promptForIntMenuOption("""
                   Toast Sandwich?
                     1) Yes   2) No
                   Your choice:\s""",1,2);
        Sandwich sandwichOrder = new Sandwich(breadChoice, sandwichSize, toppingList, extraTopping, sauceChoice, sides, toastingOption);
        order.addMenuItem(sandwichOrder);
        pressEnterToContinue();
    }

    public void addDrink(Order order){
        String size = promptForDrinkSizeString("""
                
                Choose Drink Size
                - Small
                - Medium
                - Large
                Enter size:\s""");
        String drinkFlavor = promptForString("Enter Drink Flavor: ");
        Drink drink = new Drink(size, drinkFlavor);
        order.addMenuItem(drink);
        pressEnterToContinue();
    }

    public void addChips(Order order){
        String chipsType = promptForString("Enter What Type of Chips: ");
        Chip chip = new Chip(chipsType);
        order.addMenuItem(chip);
        pressEnterToContinue();
    }

    public void checkOut(Order order) {
        List<MenuItem> items = order.getMenuItems();
        boolean containsSandwich = false;
        boolean containsDrinkOrChip = false;

        for (MenuItem item : items) {
            if (item instanceof Sandwich) {
                containsSandwich = true;
            } else if (item instanceof Chip || item instanceof Drink) {
                containsDrinkOrChip = true;
            }
        }

        if (order.orderItems().isEmpty() || !containsSandwich && !containsDrinkOrChip) {
            System.out.println("\nAdd Items to Order to Checkout");
            pressEnterToContinue();
        } else {
            System.out.println("""
                
                ================================
                          ORDER DETAILS
                ================================""");
            System.out.println(order.orderItems());
            System.out.println("================================\n" +
                    "          Total: " + order.getTotalPrice());
            int confirmCancelOrder = promptForIntMenuOption("""
                    
                    Would You Like To Confirm or Cancel Order:
                    1) Confirm   2)Cancel Order
                    Enter Option:\s""", 1, 2);

            if (confirmCancelOrder == 1) {
                receiptFileManager = new ReceiptFileManager(order);
                receiptFileManager.saveReceipt();
                pressEnterToContinue();
                runHomeScreen();
            } else {
                order = new Order();
                pressEnterToContinue();
                runHomeScreen();
            }
        }
    }

    private void pressEnterToContinue() {
        System.out.println();
        System.out.print("Press Enter to go back to the menu...");
        input.nextLine();
    }

    private String promptForDrinkSizeString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = input.nextLine().trim();
            boolean drinkSizes = answer.equalsIgnoreCase("small") || answer.equalsIgnoreCase("medium") || answer.equalsIgnoreCase("large");
            if (answer.isEmpty()) {
                System.out.println("This can't be blank.");
            } else if (answer.contains("|")) {
                System.out.println("Please don't use the | character.");
            } else if (!drinkSizes){
                System.out.println("Please enter the proper drink size.");
            }else {
                return answer;
            }
        }
    }

    private String promptForString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = input.nextLine().trim();
            if (answer.isEmpty()) {
                System.out.println("This can't be blank.");
            } else if (answer.contains("|")) {
                System.out.println("Please don't use the | character.");
            }else {
                return answer;
            }
        }
    }

    private int promptForInt(String userInput){
        while (true) {
            System.out.print(userInput);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\nPlease Enter a Number Option");
            }
        }
    }

    private int promptForIntMenuOption(String userInput, int minimum, int maximum){
        while (true) {
            int numberChoice = promptForInt(userInput);
            if(numberChoice >= minimum && numberChoice <= maximum){
                return numberChoice;
            }
            System.out.printf("\nPlease Enter a Number Option %d through %d.\n", minimum, maximum);
        }
    }

    private int promptForIntSize(String userInput){
        while (true) {
            int[] menuOptions = {4, 8, 12};
            int numberChoice = promptForInt(userInput);
            for(int option : menuOptions){
                if(numberChoice == option){
                    return option;
                }
            }
            System.out.print("\nPlease Enter a Number Option 4, 8 or 12.");
        }
    }

    private String promptForYesNoMenuOption(String userInput){
        while (true) {
            String ynChoice = promptForString(userInput);
            boolean answerChoice = ynChoice.equalsIgnoreCase("y") || ynChoice.equalsIgnoreCase("n");
            if(answerChoice){
                return ynChoice;
            }
            System.out.print("\nPlease Enter a Y or N\n");
        }
    }
}
