package Practice1;

import java.util.Scanner;

public class BooleanCombinationPractice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Robot Safety Check ===");
        
        System.out.print("Does robot have battery? (true/false): ");
        boolean hasBattery = scanner.nextBoolean();
        
        System.out.print("Are motors working? (true/false): ");
        boolean motorsWorking = scanner.nextBoolean();
        
        System.out.print("Is calibrated? (true/false): ");
        boolean isCalibrated = scanner.nextBoolean();
        
        // AND: All must be true
        System.out.println("\n--- Using AND (&&) ---");
        boolean canStart = hasBattery && motorsWorking && isCalibrated;
        System.out.println("Can start robot (all needed): " + canStart);
        
        // OR: At least one must be true
        System.out.println("\n--- Using OR (||) ---");
        // boolean hasProblem = !hasBattery || !motorsWorking || !isCalibrated;
        boolean hasProblem = !(hasBattery && motorsWorking && isCalibrated);
        System.out.println("Has problem (missing something): " + hasProblem);
        
        // NOT: Flip the value
        System.out.println("\n--- Using NOT (!) ---");
        System.out.println("Battery OK: " + hasBattery);
        System.out.println("Battery problem: " + !hasBattery);
        
        // Complex expression
        System.out.println("\n--- Complex Expression ---");
        //boolean safeToMove = (hasBattery && motorsWorking) || isCalibrated;
        boolean safeToMove = !((!hasBattery || !motorsWorking) && !isCalibrated);
        System.out.println("Safe to move (has power+motors OR calibrated): " + safeToMove);
    }
}

// changed to De morgan's law
// verified