package practica3_4;

public class Lab4_1 {
    // Задача 1: Треугольная последовательность
    public static void triangleSequence (int n) {
        int count = 0;
        for (int i = 1;count < n; i++) {
            for (int j = 0; j < i && count < n; j++) {
                System.out.print(i + " "); count++;
            }
                System.out.println();
        }
    }
    // Задача 2: 0т 1 до п
    public static void printFromiToN(int n) {
        if (n < 1) return;
            printFromiToN(n - 1);
            System.out.print(n +" *);
    }
    // Задача 5: Сумма цифр числа
    public static int sumOfDigits(int n) {
        if (n < 10) return n;
        return (n % 10) + sumOfDigits(n / 10);
    }
