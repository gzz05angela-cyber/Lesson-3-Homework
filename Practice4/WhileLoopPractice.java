package Practice4;

import java.util.Scanner;

public class WhileLoopPractice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Example 1: Count down
        System.out.println("Countdown from 10:");
        int count = 10;
        while (count > 0) {
            System.out.println(count);
            count--;
        }
        System.out.println("Liftoff!");
        
        // Example 2: Sum numbers
        System.out.print("\nEnter a number: ");
        int target = scanner.nextInt();
        
        int sum = 0;
        int current = 1;
        while (current <= target) {
            sum = sum + current;
            System.out.println("Current: " + current + ", Sum so far: " + sum);
            current++;
        }
        System.out.println("Total sum: " + sum);
        
        // Example 3: Robot movement simulation
        System.out.println("\nRobot movement simulation:");
        System.out.print("How many steps should the robot move? ");
        int steps = scanner.nextInt();
        
        int position = 0;
        while (position < steps) {
            System.out.println("Robot position: " + position);
            position++;
        }
        System.out.println("Robot reached target at position: " + position);
        
        // Example 4: User input validation
        System.out.print("\nEnter a valid speed (1-100): ");
        int speed = scanner.nextInt();
        
        while (speed < 1 || speed > 100) {
            System.out.println("Invalid speed. Please enter 1-100:");
            speed = scanner.nextInt();
        }
        System.out.println("Speed set to: " + speed);
    }
}
