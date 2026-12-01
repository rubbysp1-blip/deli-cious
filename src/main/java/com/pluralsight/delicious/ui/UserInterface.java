package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.data.ReceiptFileManager;
import com.pluralsight.delicious.model.Chip;
import com.pluralsight.delicious.model.Drink;
import com.pluralsight.delicious.model.Order;

import java.util.Scanner;

public class UserInterface {
    public Scanner input = new Scanner(System.in);
    private ReceiptFileManager receiptFileManager;
    private Order order = new Order();

    public UserInterface() {
        receiptFileManager = new ReceiptFileManager();
    }

    public void runHomeScreen(){

        //init();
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
                case 1 -> addSandwich();
                case 2 -> addDrink();
                case 3 -> addChips();
                case 4 -> checkOut();
                case 0 -> {
                    //Cancel order and go back to home screen
                    System.out.println("\nOrder Was Canceled");
                    runHomeScreen();
                }
                default -> System.out.println("Sorry Not An Option. Try Again!");

            }
            System.out.println("""
                    
                    \t\tOrder Items
                    -----------------------------------""");
            order.orderItems();
        }while (command != 0);
    }

    public void addSandwich(){
        System.out.println("Hello");
    }

    public void addDrink(){
        String size = promptForDrinkSizeString("""
                
                Choose Drink Size
                - Small
                - Medium
                - Large
                Enter size:\s""");
        String drinkFlavor = promptForString("Enter Drink Flavor: ");
        Drink drink = new Drink(size, drinkFlavor);
        order.addMenuItem(drink);
//        System.out.println("-----------------------------------");
//        order.orderItems();
    }

    public void addChips(){
        String chipsType = promptForString("Enter What Type of Chips: ");
        Chip chip = new Chip(chipsType);
        order.addMenuItem(chip);
//        System.out.println("-----------------------------------");
//        order.orderItems();
    }

    public void checkOut(){
        System.out.println("Ola");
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
}
