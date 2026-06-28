package Practice5;

import java.util.Scanner;

public class NestedStructures {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Example 1: Loop with conditional inside
        System.out.println("Checking even/odd numbers 1-10:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is even");
            } else {
                System.out.println(i + " is odd");
            }
        }
        
        // Example 2: Robot fleet status
        System.out.println("\nRobot Fleet Status:");
        int[] robotBatteries = {100, 45, 20, 85, 10};
        
        for (int i = 0; i < robotBatteries.length; i++) {
            System.out.print("Robot " + i + ": ");
            
            if (robotBatteries[i] > 50) {
                System.out.println("Good condition");
            } else if (robotBatteries[i] > 20) {
                System.out.println("Needs charging soon");
            } else {
                System.out.println("CRITICAL - Charge now!");
            }
        }
        
        // Example 3: Times table generator
        System.out.print("\nWhich times table? (1-10): ");
        int table = scanner.nextInt();
        
        int multiplier = 1;
        while (multiplier <= 10) {
            int result = table * multiplier;
            if (result % 2 == 0) {
                System.out.println(table + " × " + multiplier + " = " + result + " (even)");
            } else {
                System.out.println(table + " × " + multiplier + " = " + result + " (odd)");
            }
            multiplier++;
        }
        
        // Example 4: Nested loops (pattern printing)
        System.out.println("\nPattern (triangle):");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Try 1: 
        System.out.println("\n Grade Calculator for students");
        int[] scores = {45,67,79,70,89,90,100};
        for (int i = 0; i < scores.length; i++){
            System.out.print("Student " + (i + 1) + " (Score: " + scores[i] + "): ");
            char grade;
            int scoreRange = scores[i] / 10; 
            
            switch (scoreRange) {
                case 10:
                case 9:
                    grade = 'A';
                    System.out.println("Excellent! Grade: " + grade);
                    break;
                case 8:
                    grade = 'B';
                    System.out.println("Good job! Grade: " + grade);
                    break;
                case 7:
                    grade = 'C';
                    System.out.println("Satisfactory. Grade: " + grade);
                    break;
                case 6:
                    grade = 'D';
                    System.out.println("Needs improvement. Grade: " + grade);
                    break;
                default:
                    grade = 'F';
                    System.out.println("FAILING. Grade: " + grade);
                    break;
            }
        }

        //Try 2
        System.out.println("\n=== Multiplication Table with Switch ===");
        System.out.print("Enter table size (2-5): ");
        int size = scanner.nextInt();
        
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                int product = i * j;
                
                switch (product) {
                    case 1:
                        System.out.print("  1 (unit) ");
                        break;
                    case 2:
                    case 3:
                    case 5:
                    case 7:
                        System.out.print("  " + product + " (prime) ");
                        break;
                    case 4:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 16:
                    case 18:
                    case 20:
                    case 21:
                    case 25:
                        System.out.print("  " + product + " (composite) ");
                        break;
                    default:
                        System.out.print("  " + product + " ");
                        break;
                }
            }
            System.out.println();
        }
    }
}