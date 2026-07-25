import java.util.Scanner;

public class MedianFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int arraySize = scanner.nextInt();
        int[] numbers = new int[arraySize];
        for (int index = 0; index < arraySize; index++) {
            numbers[index] = scanner.nextInt();
        }

        sortNumbers(numbers);

        double median = calculateMedian(numbers);

        if (median == (long) median) {
            System.out.println((long) median);
        } else {
            System.out.println(median);
        }
    }

    public static void sortNumbers(int[] numbers) {
        int length = numbers.length;
        for (int i = 0; i < length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < length - 1 - i; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temporary = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temporary;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static double calculateMedian(int[] numbers) {
        int length = numbers.length;
        int middle = length / 2;

        if (length % 2 == 0) {
            return (numbers[middle - 1] + numbers[middle]) / 2.0;
        } else {
            return numbers[middle];
        }
    }
}