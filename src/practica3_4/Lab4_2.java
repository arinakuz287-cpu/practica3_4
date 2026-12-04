package practica3_4;
import java.util.Scanner;

public class Lab4_2 {
    //Задание 1
    public void exceptionDemo1() {
        System.out.println(2 / 0);
    }

    public void exceptionDemo2() {
        System.out.println(2.0 / 0.0);
    }

    public void exceptionDemo3() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Попытка деления на 0");
        }
    }

    //Задание 2
    public void exceptionDemo4() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String intString = myScanner.next();
        int i = Integer.parseInt(intString);
        System.out.println(2 / i);
    }

    public void exceptionDemo5() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Неверный ввод: это число не целое");
        } catch (ArithmeticException e) {
            System.out.println("Попытка деления на 0");
        }
    }

    //Задание 3
    public void exceptionDemo6() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (Exception e) {
            System.out.println("Поймано исключение: " + e);
        }
    }

    //Задание 4
    public void exceptionDemo7() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Неверный ввод: это число не целое");
        } catch (ArithmeticException e) {
            System.out.println("Попытка деления на 0");
        } finally {
            System.out.println("Блок выполнен");
        }
    }

    //Задание 5
    public void getDetails1(String key) {
        if (key == null) {
            throw new NullPointerException("нулевой ключ в getDetails");
        }
        System.out.println("данные для " + key);
    }

    public void getDetails2(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("нулевой ключ в getDetails");
            }
            System.out.println("данные для " + key);
        } catch (NullPointerException e) {
            System.out.println("Поймано: " + e.getMessage());
        }
    }

    //Задание 6
    public void printMessage6(String key) {
        try {
            String message = getDetails6(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Поймано в printMessage: " + e.getMessage());
        }
    }

    public String getDetails6(String key) {
        if (key == null) {
            throw new NullPointerException("нулевой ключ в getDetails");
        }
        return "данные для " + key;
    }

    //Задание 7
    public void getKey7() throws Exception {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите ключ: ");
        String key = myScanner.next();
        printDetails7(key);
    }

    public void printDetails7(String key) throws Exception {
        try {
            String message = getDetails7(key);
            System.out.println(message);
        } catch (Exception e) {
            throw e;
        }
    }

    private String getDetails7(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Ключ установлен в пустую строку");
        }
        return "данные для " + key;
    }

    //Задание 8
    public void getKey8() {
        Scanner myScanner = new Scanner(System.in);
        boolean success = false;
        while (!success) {
            try {
                System.out.print("Введите ключ (пустая строка для вызова ошибки: ");
                String key = myScanner.next();
                printDetails8(key);
                success = true;
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Попробуйте снова.");
            }
        }
    }

    public void printDetails8(String key) throws Exception {
        String message = getDetails8(key);
        System.out.println(message);
    }

    private String getDetails8(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Ключ установлен в пустую строку");
        }
        return "данные для " + key;
    }

    public static void main(String[] args) {
        Lab4_2 app = new Lab4_2();

        System.out.println("Задание 1.1");
        try {
            app.exceptionDemo1();
        } catch (ArithmeticException e) {
            System.out.println("Поймано: " + e);
        }

        System.out.println("\nЗадание 1.2");
        app.exceptionDemo2();

        System.out.println("\nЗадание 1.3");
        app.exceptionDemo3();

        System.out.println("\nЗадание 2");
        app.exceptionDemo5();

        System.out.println("\nЗадание 3");
        app.exceptionDemo6();

        System.out.println("\nЗадание 4");
        app.exceptionDemo7();

        System.out.println("\nЗадание 5");
        app.getDetails2(null);

        System.out.println("\nЗадание 6");
        app.printMessage6(null);

        System.out.println("\nЗадание 7");
        try {
            app.getKey7();
        } catch (Exception e) {
            System.out.println("Поймано в main: " + e.getMessage());
        }

        System.out.println("\nЗадание 8");
        app.getKey8();
    }
}
