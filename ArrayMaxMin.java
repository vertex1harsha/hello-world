import java.util.Scanner;

public class ArrayMaxMin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Size must be greater than zero.");
        } else {
            int[] numbers = new int[size];

            System.out.println("Enter array elements:");
            for (int i = 0; i < size; i++) {
                numbers[i] = scanner.nextInt();
            }

            int maximum = numbers[0];
            int minimum = numbers[0];

            for (int i = 1; i < size; i++) {
                if (numbers[i] > maximum) {
                    maximum = numbers[i];
                }
                if (numbers[i] < minimum) {
                    minimum = numbers[i];
                }
            }

            System.out.println("Maximum: " + maximum);
            System.out.println("Minimum: " + minimum);
        }

        scanner.close();
    }
}
