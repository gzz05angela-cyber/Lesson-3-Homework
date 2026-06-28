package Practice6;

import java.util.Scanner;

public class RobotController2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int position = 0;
        int battery = 100;
        boolean running = true;
        int speed = 1;
        int direction = 1; 
        int x = 0, y = 0; 
        int tasksCompleted = 0;
        
        System.out.println("========== ROBOT CONTROLLER ==========");
        System.out.println("Commands: MOVE, MOVE_2D, STATUS, CHARGE, STOP");
        System.out.println("          SPEED, DIRECTION, TASK, RESET, HELP");
        System.out.println();
        
        while (running) {
            System.out.print("Enter command: ");
            String command = scanner.nextLine().toUpperCase();
            
            switch (command) {
                case "MOVE":
                    if (battery > 10) {
                        position = position + (5 * speed);
                        if (position < 0) {
                            System.out.println("Boundary hit! Cannot move backward past position 0.");
                            position = 0;
                        } else {
                            battery = battery - (5 * speed);
                            System.out.println("Robot moved. Position: " + position + ", Battery: " + battery + "%");
                        }
                    } else {
                        System.out.println("Battery too low to move! (Need at least 10%)");
                    }
                    break;
                    
                case "MOVE_2D":
                    if (battery > 15) {
                        System.out.print("Enter X direction (-5 to 5): ");
                        int dx = scanner.nextInt();
                        System.out.print("Enter Y direction (-5 to 5): ");
                        int dy = scanner.nextInt();
                        scanner.nextLine(); // consume newline
                        
                        if (Math.abs(dx) > 5 || Math.abs(dy) > 5) {
                            System.out.println("Direction values must be between -5 and 5!");
                        } else if (dx == 0 && dy == 0) {
                            System.out.println("No movement! Both values are zero.");
                        } else {
                            int oldX = x, oldY = y;
                            x += dx;
                            y += dy;
                            
                            // Boundary check
                            if (Math.abs(x) > 100 || Math.abs(y) > 100) {
                                System.out.println("Boundary reached! Cannot move outside -100 to 100 range.");
                                x = oldX;
                                y = oldY;
                            } else {
                                battery -= 15;
                                System.out.println("Robot moved to position: (" + x + ", " + y + ")");
                                System.out.println("Battery: " + battery + "%");
                            }
                        }
                    } else {
                        System.out.println("Battery too low for 2D movement! (Need at least 15%)");
                    }
                    break;
                    
                case "STATUS":
                    System.out.println("========== ROBOT STATUS ==========");
                    System.out.println("Position: " + position);
                    System.out.println("2D Position: (" + x + ", " + y + ")");
                    System.out.println("Battery: " + battery + "%");
                    System.out.println("Speed: " + speed);
                    System.out.println("Direction: " + (direction == 1 ? "Forward" : "Backward"));
                    System.out.println("Tasks Completed: " + tasksCompleted);
                    
                    if (battery > 50) {
                        System.out.println("Status: Good");
                    } else if (battery > 20) {
                        System.out.println("Status: Low battery warning");
                    } else {
                        System.out.println("Status: CRITICAL - Charging required");
                    }
                    
                    if (position > 100) {
                        System.out.println("Warning: Position exceeds 100!");
                    }
                    break;
                    
                case "CHARGE":
                    int chargeAmount = 100 - battery;
                    battery = 100;
                    System.out.println("Robot fully charged! (Added " + chargeAmount + "% battery)");
                    break;
                    
                case "SPEED":
                    System.out.print("Enter speed (1-5): ");
                    int newSpeed = scanner.nextInt();
                    scanner.nextLine();
                    if (newSpeed >= 1 && newSpeed <= 5) {
                        speed = newSpeed;
                        System.out.println("Speed set to " + speed);
                    } else {
                        System.out.println("Invalid speed! Must be between 1 and 5.");
                    }
                    break;
                    
                case "DIRECTION":
                    System.out.print("Enter direction (F=forward, B=backward): ");
                    String dir = scanner.nextLine().toUpperCase();
                    if (dir.equals("F")) {
                        direction = 1;
                        System.out.println("Direction set to FORWARD");
                    } else if (dir.equals("B")) {
                        direction = -1;
                        System.out.println("Direction set to BACKWARD");
                    } else {
                        System.out.println("Invalid direction! Use F or B.");
                    }
                    break;
                    
                case "TASK":
                    if (battery > 20) {
                        tasksCompleted++;
                        battery -= 20;
                        System.out.println("Task " + tasksCompleted + " completed!");
                        System.out.println("Battery now: " + battery + "%");
                        
                        if (tasksCompleted % 5 == 0) {
                            System.out.println("ACHIEVEMENT: " + tasksCompleted + " tasks completed!");
                        }
                    } else {
                        System.out.println("Not enough battery to complete task! (Need 20%)");
                    }
                    break;
                    
                case "RESET":
                    position = 0;
                    x = 0;
                    y = 0;
                    battery = 100;
                    speed = 1;
                    direction = 1;
                    tasksCompleted = 0;
                    System.out.println("Robot reset to default settings!");
                    break;
                    
                case "HELP":
                    System.out.println("========== COMMAND LIST ==========");
                    System.out.println("MOVE     - Move forward (uses 5% battery per unit)");
                    System.out.println("MOVE_2D  - Move in 2D space (uses 15% battery)");
                    System.out.println("STATUS   - Display current robot status");
                    System.out.println("CHARGE   - Fully recharge battery");
                    System.out.println("SPEED    - Set movement speed (1-5)");
                    System.out.println("DIRECTION- Set direction (F=forward, B=backward)");
                    System.out.println("TASK     - Perform a task (uses 20% battery)");
                    System.out.println("RESET    - Reset all values to default");
                    System.out.println("STOP     - Shut down the robot");
                    System.out.println("HELP     - Display this help menu");
                    break;
                    
                case "STOP":
                    System.out.println("Shutting down robot...");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Unknown command! Type HELP for available commands.");
                    break;
            }
            
            System.out.println();
        }
        
        scanner.close();
    }
}