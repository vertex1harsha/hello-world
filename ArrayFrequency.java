import java.util.Scanner;

public class ArrayFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Size must be greater than zero.");
        } else {
            int[] numbers = new int[size];
            boolean[] counted = new boolean[size];

            System.out.println("Enter array elements:");
            for (int i = 0; i < size; i++) {
                numbers[i] = scanner.nextInt();
            }

            int mostFrequent = numbers[0];
            int highestCount = 0;
            int uniqueCount = 0;

            System.out.println("\nNumber frequencies:");
            for (int i = 0; i < size; i++) {
                if (!counted[i]) {
                    int count = 1;

                    for (int j = i + 1; j < size; j++) {
                        if (numbers[i] == numbers[j]) {
                            count++;
                            counted[j] = true;
                        }
                    }

                    uniqueCount++;
                    System.out.println(numbers[i] + " appears " + count + " time(s)");

                    if (count > highestCount) {
                        highestCount = count;
                        mostFrequent = numbers[i];
                    }
                }
            }

            System.out.println("\nDistinct numbers: " + uniqueCount);
            System.out.println("Most frequent: " + mostFrequent);
            System.out.println("Occurrences: " + highestCount);
            System.out.println("If tied, the first appearing number is shown.");
        }

        scanner.close();
    }
}
