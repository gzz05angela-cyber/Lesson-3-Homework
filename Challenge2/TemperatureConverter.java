package Challenge2;

import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("========== TEMPERATURE CONVERTER ==========");
        System.out.println("Convert between Celsius and Fahrenheit");
        System.out.println();

        while (running){
            System.out.println("Select conversion type:");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Exit");
            System.out.print("Choice: ");

            while(!scanner.hasNextInt()){
                System.out.println("Invalid input. Please select between 1-3");
                scanner.next();
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    celciustofahrenheit(scanner);
                    break;
                case 2:
                    fahrenheittocelcius(scanner);
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid.");
                    break;
            }
            System.out.println();
        }
        scanner.close();
    }

    public static void celciustofahrenheit(Scanner scanner){
        double celsius = getValidTemperature(scanner, "Enter temperature in Celsius: ");
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.printf("%.2f°C = %.2f°F%n", celsius, fahrenheit);
    }

    public static void fahrenheittocelcius(Scanner scanner){
        double fahrenheit = getValidTemperature(scanner, "Enter temperature in Fahrenheit:");
        double celsius = (fahrenheit - 32) * 5/9;
        System.out.printf("%.2f°F = %.2f°C%n", fahrenheit, celsius);
    }

    public static double getValidTemperature(Scanner scanner, String prompt){
        double temperature;
        
        while (true) {
            System.out.print(prompt);
            
            if (scanner.hasNextDouble()) {
                temperature = scanner.nextDouble();
                scanner.nextLine(); 
                return temperature;
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.next(); 
            }
        }
    }

}
