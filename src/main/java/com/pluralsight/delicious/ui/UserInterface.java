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
        System.out.println("Welcome to Deli-cious");
        while (true){

            int command = promptForInt("""               
                    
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
        System.out.println("Hello");
    }

    public void addSandwich(){

    }

    public void addDrink(){

    }

    public void addChips(){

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
