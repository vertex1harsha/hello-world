import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Size must be greater than zero.");
        } else {
            int[] numbers = new int[size];
            long sum = 0;

            System.out.println("Enter array elements:");
            for (int i = 0; i < size; i++) {
                numbers[i] = scanner.nextInt();
            }

            for (int i = 0; i < size; i++) {
                sum = sum + numbers[i];
            }

            double average = (double) sum / size;
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + average);
        }

        scanner.close();
    }
}
