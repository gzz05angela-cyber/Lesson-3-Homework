package Practice6;

import java.util.Scanner;

public class RobotController1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int position = 0;
        int battery = 100;
        boolean running = true;
        
        System.out.println("========== ROBOT CONTROLLER ==========");
        System.out.println("Commands: MOVE, STATUS, CHARGE, STOP");
        System.out.println();
        
        while (running) {
            System.out.print("Enter command: ");
            String command = scanner.nextLine().toUpperCase();
            
            if (command.equals("MOVE")) {
                if (battery > 10) {
                    position = position + 5;
                    battery = battery - 5;
                    System.out.println("Robot moved. Position: " + position + ", Battery: " + battery + "%");
                } else {
                    System.out.println("Battery too low to move!");
                }
            } 
            else if (command.equals("STATUS")) {
                System.out.println("Position: " + position);
                System.out.println("Battery: " + battery + "%");
                
                if (battery > 50) {
                    System.out.println("Status: Good");
                } else if (battery > 20) {
                    System.out.println("Status: Low battery warning");
                } else {
                    System.out.println("Status: CRITICAL - Charging required");
                }
            }
            else if (command.equals("CHARGE")) {
                battery = 100;
                System.out.println("Robot fully charged!");
            }
            else if (command.equals("STOP")) {
                System.out.println("Shutting down robot...");
                running = false;
            }
            else {
                System.out.println("Unknown command");
            }
            
            System.out.println();
        }
    }
}
