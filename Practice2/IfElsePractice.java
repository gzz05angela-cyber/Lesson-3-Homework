package Practice2;

import java.util.Scanner;

public class IfElsePractice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Example 1: Simple if/else
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        // TODO: Write if/else that checks if age >= 18
        // Print "You are an adult" or "You are a minor"
        if (age >= 18) {
            System.out.println("You are an adult");
        } else {
            System.out.println("You are a minor");
        }
        
        // Example 2: Multiple conditions with else if (Grading)
        System.out.print("Enter a test score (0-100): ");
        int score = scanner.nextInt();
        
        // TODO: Write if/else if/else to assign grades:
        // 90+: A, 80+: B, 70+: C, 60+: D, <60: F
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        // Example 3: Robot battery check
        System.out.print("Enter robot battery percentage (0-100): ");
        int battery = scanner.nextInt();
        
        // TODO: Write if/else if/else for battery status:
        // >50: "Battery is good"
        // >20: "Battery is low, consider charging"
        // else: "CRITICAL: Return to charging station!"
        if (battery > 50) {
            System.out.println("Battery is good");
        } else if (battery > 20) {
            System.out.println("Battery is low, consider charging.");
        } else {
            System.out.println("CRITICAL: Return to charging station!");
        }
    }
}
