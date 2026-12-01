package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.data.ReceiptFileManager;

import java.util.Scanner;

public class UserInterface {
    public Scanner input = new Scanner(System.in);
    private ReceiptFileManager receiptFileManager;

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
        }while (command != 0);
    }

    public void addSandwich(){
        System.out.println("Hello");
    }

    public void addDrink(){
        System.out.println("Hi");
    }

    public void addChips(){
        System.out.println("Hola");
    }

    public void checkOut(){
        System.out.println("Ola");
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
