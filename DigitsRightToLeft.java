import java.util.Scanner;

public class DigitsRightToLeft {
    public static void printDigitsReverse(int n) {
        if (n < 10) {
            System.out.print(n + " ");
            return;
        }
        System.out.print(n % 10 + " ");
        printDigitsReverse(n / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите натуральное число N: ");
        int n = scanner.nextInt();

        System.out.print("Цифры числа справа налево: ");
        printDigitsReverse(n);

        scanner.close();
    }
}