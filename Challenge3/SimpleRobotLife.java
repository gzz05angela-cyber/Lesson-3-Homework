package Challenge3;

import java.util.Random;
import java.util.Scanner;

public class SimpleRobotLife {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int r1x = 0, r1y = 0;
        int r2x = 10, r2y = 10;
        int r3x = 20, r3y = 20;

        int round = 0;
        
        System.out.println("========== ROBOT LIFE SIMULATION ==========");
        System.out.println("3 robots on a 20x20 grid");
        System.out.println("Press Enter each round, type 'quit' to exit");
        System.out.println();

        while (true){
            round++;
            System.out.println("\n--- Round " + round + " ---");

            System.out.println("Robot 1: (" +r1x + "," +r1y + ")");
            System.out.println("Robot 1: (" +r2x + "," +r2y + ")");
            System.out.println("Robot 1: (" +r3x + "," +r3y + ")");

            boolean collision = false;
            if (r1x==r2x && r1y==r2y){
                System.out.println("Robot 1 and Robot 2 collided");
                collision = true;
            }
            if (r2x==r3x && r2y==r3y){
                System.out.println("Robot 2 and Robot 3 collided");
                collision = true;
            }
            if(r1x==r3x && r1y==r3y){
                System.out.println("Robot 1 and Robot 3 collided");
                collision = true;
            }
            if(!collision){
                System.out.println("No collision.");
            }

            r1x = move(r1x, random);
            r1y = move(r1y, random);
            r2x = move(r2x, random);
            r2y = move(r2y, random);
            r3x = move(r3x, random);
            r3y = move(r3y, random);
            
            System.out.print("Press Enter to continue (or 'quit'): ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("quit")) {
                System.out.println("\nSimulation ended after " + round + " rounds!");
                break;
            }
        }

        scanner.close();
    }

    public static int move(int pos, Random random){
        int move = random.nextInt(3)-1;
        pos += move;
        if (pos < 0) return 0;
        if (pos > 20) return 20;
        return pos;
    }
}
