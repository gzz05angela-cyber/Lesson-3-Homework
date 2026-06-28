package Challenge1;

import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int target = (int)(Math.random()*11);
        int maxTry = 5;
        int attempts = 0;
        boolean isCorrect = false;

        System.out.println("========== NUMBER GUESSING GAME ==========");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxTry + " attempts to guess it!");
        System.out.println();

        while (attempts < maxTry && !isCorrect){
            int remaining = maxTry - attempts;
            int guess = scanner.nextInt();
            System.out.print("Attempt " + (attempts + 1) + "/" + maxTry + " (Remaining: " + remaining + "): ");
            attempts++;

            if (guess < 0 || guess > 10) {
                System.out.println("Number must be between 0 and 10!");
                attempts--;
                continue;
            }

            if (guess == target){
                isCorrect = true;
                System.out.println("You got it.");
            }

            else if (guess < target){
                System.out.println("Too low, guess higher");
                if (target - guess <= 2){
                    System.out.println("You are very near");
                } else if (target - guess <=6){
                    System.out.println("A bit too far");
                } 
            } 
            
            else {
                System.out.println("Too high, guess lower");
                if (guess - target <= 2){
                    System.out.println("You are very near");
                } else if (guess - target <=6){
                    System.out.println("A bit too far");
                }
            }

        }

        if (!isCorrect && attempts < maxTry) {
                if (attempts == maxTry - 1) {
                    System.out.println("LAST CHANCE!");
                }
        }
        System.out.println();

        if (!isCorrect) {
            System.out.println("GAME OVER! You've used all " + maxTry + " attempts.");
        }

        System.out.print("\nWould you like to play again? (yes/no): ");
        String playAgain = scanner.nextLine().toLowerCase();
        if (playAgain.equals("yes") || playAgain.equals("y")) {
            System.out.println("\nStarting new game...\n");
            main(args); 
        } else {
            System.out.println("Thanks for playing! ");
        }
        
        scanner.close();
    }
}
