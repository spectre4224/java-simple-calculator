import java.util.Scanner;

/**
 * A simple command-line calculator application that performs
 * basic arithmetic operations: addition, subtraction, multiplication, and division.
 */
public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculation = true;
        
        System.out.println("Welcome to Simple Calculator!");
        System.out.println("============================");
        
        while (continueCalculation) {
            // Get first number
            System.out.print("Enter first number: ");
            double num1;
            try {
                num1 = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the input buffer
                continue;
            }
            
            // Get operation
            System.out.print("Enter operation (+, -, *, /): ");
            scanner.nextLine(); // Consume the newline
            String operation = scanner.nextLine();
            
            // Get second number
            System.out.print("Enter second number: ");
            double num2;
            try {
                num2 = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the input buffer
                continue;
            }
            
            // Perform calculation based on operation
            double result = 0;
            boolean validOperation = true;
            
            switch (operation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                        validOperation = false;
                    } else {
                        result = num1 / num2;
                    }
                    break;
                default:
                    System.out.println("Error: Invalid operation. Please use +, -, *, or /");
                    validOperation = false;
            }
            
            // Display result
            if (validOperation) {
                System.out.println("Result: " + num1 + " " + operation + " " + num2 + " = " + result);
            }
            
            // Ask if user wants to continue
            System.out.print("Do you want to perform another calculation? (y/n): ");
            scanner.nextLine(); // Consume the newline
            String choice = scanner.nextLine();
            
            if (!choice.equalsIgnoreCase("y")) {
                continueCalculation = false;
            }
        }
        
        System.out.println("Thank you for using Simple Calculator!");
        scanner.close();
    }
}