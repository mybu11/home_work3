import java.util.Scanner;

public class ShippingCapacityFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int packageCount = scanner.nextInt();
        int[] weights = new int[packageCount];
        for (int i = 0; i < packageCount; i++) {
            weights[i] = scanner.nextInt();
        }

        int days = scanner.nextInt();

        System.out.println(findMinimumCapacity(weights, days));
    }

    public static int findMinimumCapacity(int[] weights, int days) {
        int lowerBound = findMaximumWeight(weights);
        int upperBound = findTotalWeight(weights);

        while (lowerBound < upperBound) {
            int middleCapacity = lowerBound + (upperBound - lowerBound) / 2;

            if (canShipWithinDays(weights, days, middleCapacity)) {
                upperBound = middleCapacity;
            } else {
                lowerBound = middleCapacity + 1;
            }
        }

        return lowerBound;
    }

    public static boolean canShipWithinDays(int[] weights, int days, int capacity) {
        int requiredDays = 1;
        int currentLoad = 0;

        for (int i = 0; i < weights.length; i++) {
            if (currentLoad + weights[i] > capacity) {
                requiredDays++;
                currentLoad = 0;
            }
            currentLoad += weights[i];
        }

        return requiredDays <= days;
    }

    public static int findMaximumWeight(int[] weights) {
        int maximum = weights[0];
        for (int i = 1; i < weights.length; i++) {
            if (weights[i] > maximum) {
                maximum = weights[i];
            }
        }
        return maximum;
    }

    public static int findTotalWeight(int[] weights) {
        int total = 0;
        for (int i = 0; i < weights.length; i++) {
            total += weights[i];
        }
        return total;
    }
}