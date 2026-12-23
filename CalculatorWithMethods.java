import java.util.Scanner;

public class CalculatorWithMethods {
    static double add(double a, double b) {
        return a + b;
    }

    static double subtract(double a, double b) {
        return a - b;
    }

    static double multiply(double a, double b) {
        return a * b;
    }

    static double divide(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                double first = scanner.nextDouble();
                System.out.print("Enter second number: ");
                double second = scanner.nextDouble();

                if (choice == 1) {
                    System.out.println("Result: " + add(first, second));
                } else if (choice == 2) {
                    System.out.println("Result: " + subtract(first, second));
                } else if (choice == 3) {
                    System.out.println("Result: " + multiply(first, second));
                } else if (second == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println("Result: " + divide(first, second));
                }
            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice.");
            }

            System.out.println();
        } while (choice != 5);

        scanner.close();
    }
}
