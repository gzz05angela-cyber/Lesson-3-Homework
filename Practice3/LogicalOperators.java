package Practice3;

import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter robot speed (0-100): ");
        int speed = scanner.nextInt();
        
        System.out.print("Enter battery voltage (0-15): ");
        double battery = scanner.nextDouble();
        
        // AND operator (&&): both conditions must be true
        // TODO: Check if speed > 0 AND battery > 10
        if (speed > 0 && battery > 10) {
            System.out.println("Robot is ready to move");
        }
        
        // OR operator (||): at least one condition must be true
        // TODO: Check if speed == 0 OR battery < 5
        if (speed == 0 || battery < 5) {
            System.out.println("Robot is disabled");
        }
        
        // NOT operator (!): reverses boolean
        // TODO: Check if robot is NOT moving
        boolean isMoving = speed > 0;
        if (!isMoving) {
            System.out.println("Robot is stationary");
        }
        
        // Complex condition: (speed >= 50 AND battery > 8) OR speed == 100
        // TODO: Fill in the blanks for full power mode
        if ((speed >= 50 && battery > 8) || speed == 100) {
            System.out.println("Full power mode available");
        }
        
        // Robot safety check
        // TODO: Check if battery > 5 AND speed > 0 AND speed <= 100
        if (battery > 5 && speed > 0 && speed <=100) {
            System.out.println("Safe to operate");
        } else {
            System.out.println("Operation not safe");
        }

        if (!(battery <= 90 || speed <= 13)){
            System.out.println("Robot is overloaded");
        }
    }
}
