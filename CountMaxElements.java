import java.util.Scanner;

public class CountMaxElements {
    public static void findMaxAndCount() {
        Scanner scanner = new Scanner(System.in);
        int[] result = findMaxCount(scanner);
        System.out.println("Количество элементов, равных максимуму: " + result[1]);
        scanner.close();
    }

    private static int[] findMaxCount(Scanner scanner) {
        int num = scanner.nextInt();

        if (num == 0) {
            return new int[]{Integer.MIN_VALUE, 0};
        }

        int[] nextResult = findMaxCount(scanner);
        int currentMax = nextResult[0];
        int currentCount = nextResult[1];

        if (num > currentMax) {
            return new int[]{num, 1};
        } else if (num == currentMax) {
            return new int[]{currentMax, currentCount + 1};
        } else {
            return new int[]{currentMax, currentCount};
        }
    }

    public static void main(String[] args) {
        System.out.println("Введите последовательность натуральных чисел (завершите нулем):");
        findMaxAndCount();
    }
}