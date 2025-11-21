import java.util.Scanner;

public class DigitsLeftToRight {
    public static void printDigits(int n) {
        if (n < 10) {
            System.out.print(n + " ");
            return;
        }
        printDigits(n / 10);
        System.out.print(n % 10 + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите натуральное число N: ");
        int n = scanner.nextInt();

        System.out.print("Цифры числа слева направо: ");
        printDigits(n);

        scanner.close();
    }
}