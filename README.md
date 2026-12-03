# POS Delicious

The app is a point of sale system for a deli store that allows you to order
a drink, chips and modify your sandwich. 

## Features

- Make A New Order
- Exit - exit the application
- Add Sandwich
- Add Drink
- Add Chips
- Checkout
- Cancel Order

## How to run it

1. Clone the repository and open it in IntelliJ
2. Run `App.java`
3. Type a number option

## Screenshots

![delicious-diagram](images/delicious-diagram.png)

![order-screen](images/order-screen.png)

## Interesting code

[One piece of code you're proud of, and a sentence about why.]
It was interesting to create a helper for the menu options so each could be modified
to there number options. The helper method help me a lot and I struggled a bit.

```java
private int promptForIntMenuOption(String userInput, int minimum, int maximum){
    while (true) {
        int numberChoice = promptForInt(userInput);
        if(numberChoice >= minimum && numberChoice <= maximum){
            return numberChoice;
        }
        System.out.printf("\nPlease Enter a Number Option %d through %d.\n", minimum, maximum);
    }
}
```

## Author

Ruby Santos, Year Up Java Academy