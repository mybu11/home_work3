import java.util.Scanner;

public class KthSmallestFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int arraySize = scanner.nextInt();
        int[] numbers = new int[arraySize];
        for (int index = 0; index < arraySize; index++) {
            numbers[index] = scanner.nextInt();
        }

        int position = scanner.nextInt();

        sortNumbers(numbers);

        System.out.println(numbers[position - 1]);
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
}