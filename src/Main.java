import java.util.Scanner;

public class Main {
    // Addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    public static double sub(double a, double b) {
        return a - b;
    }

    // Multiplication
    public static double multiplication(double a, double b) {
        return a * b;
    }

    // Division
    public static double div(double a, double b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero.");
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nChoose calculation:\n1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Exit");
            int choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                switch (choice) {
                    case 1 -> System.out.printf("Result: %.2f%n", add(num1, num2));
                    case 2 -> System.out.printf("Result: %.2f%n", sub(num1, num2));
                    case 3 -> System.out.printf("Result: %.2f%n", multiplication(num1, num2));
                    case 4 -> System.out.printf("Result: %.2f%n", div(num1, num2));
                }
            } else if (choice == 5) {
                running = false;
                System.out.println("Calculator closed.");
            } else {
                System.out.println("Enter a valid option.");
            }
        }

        sc.close();
    }
}
