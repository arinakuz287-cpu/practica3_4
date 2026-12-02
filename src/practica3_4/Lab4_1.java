package practica3_4;
import java.util.Scanner;

public class Lab4_1 {

    public static int sumDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return n % 10 + sumDigits(n / 10);
    }

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nПРАКТИКА 4.1");
        System.out.print("Введите число для подсчета суммы цифр: ");
        int n = scanner.nextInt();
        System.out.println("Сумма цифр: " + sumDigits(n));
    }
}
