import java.util.Scanner;

class Calculator {
    
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    
    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed!");
            return Double.NaN;
        }
        return a / b;
    }
}

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        System.out.print("Choose operation (+, -, *, /): ");
        char operator = scanner.next().charAt(0);

        double result;

        
        switch (operator) {
            case '+':
                result = calc.add(num1, num2);
                System.out.println("Result = " + result);
                break;
            case '-':
                result = calc.subtract(num1, num2);
                System.out.println("Result = " + result);
                break;
            case '*':
                result = calc.multiply(num1, num2);
                System.out.println("Result = " + result);
                break;
            case '/':
                result = calc.divide(num1, num2);
                if (!Double.isNaN(result)) {
                    System.out.println("Result = " + result);
                }
                break;
            default:
                System.out.println("Invalid operator! Please choose +, -, *, or /.");
        }

        scanner.close();
    }
}

