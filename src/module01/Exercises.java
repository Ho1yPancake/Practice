package module01;

import java.util.Arrays;
import java.util.Scanner;

public class Exercises {
    private static Scanner scanner = new Scanner(System.in);

    public static void setScanner(Scanner input) {
        scanner = input;
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    // Task 1
    public static void task1() {
        System.out.println("Fall seven times");
        System.out.println("and");
        System.out.println("stand up eight");
    }

    // Task 2
    public static void task2() {
        System.out.print("Первое число: ");
        double a = Double.parseDouble(scanner.nextLine());
        System.out.print("Второе число: ");
        double b = Double.parseDouble(scanner.nextLine());
        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        System.out.println("Произведение: " + (a * b));
    }

    // Task 3
    public static void task3() {
        int number = readInt("Введите четырёхзначное число: ");
        if (number >= 1000 && number <= 9999) {
            int a = number % 10;
            int b = number / 10 % 10;
            int c = number / 100 % 10;
            int d = number / 1000;
            System.out.println("Число наоборот: " + a + b + c + d);
        } else {
            System.out.println("Нужно ввести четырёхзначное положительное число.");
        }
    }

    // Task 4
    public static void task4() {
        int hour = readInt("Введите час от 0 до 23: ");
        if (hour < 0 || hour > 23) System.out.println("Неверный час.");
        else if (hour < 6) System.out.println("Good Night");
        else if (hour < 13) System.out.println("Good Morning");
        else if (hour < 17) System.out.println("Good Day");
        else System.out.println("Good Evening");
    }

    // Task 5
    public static void task5() {
        int number = readInt("Введите шестизначное число: ");
        if (number < 100000 || number > 999999) {
            System.out.println("Нужно ввести шестизначное число.");
            return;
        }
        int first = number / 1000;
        int second = number % 1000;
        int sum1 = first / 100 + first / 10 % 10 + first % 10;
        int sum2 = second / 100 + second / 10 % 10 + second % 10;
        if (sum1 == sum2) System.out.println("Счастливое число");
        else System.out.println("Обычное число");
    }

    // Task 6
    public static void task6() {
        int number = readInt("Введите число от 1 до 100: ");
        if (number < 1 || number > 100) System.out.println("Число должно быть от 1 до 100.");
        else if (number % 3 == 0 && number % 5 == 0) System.out.println("Fizz Buzz");
        else if (number % 3 == 0) System.out.println("Fizz");
        else if (number % 5 == 0) System.out.println("Buzz");
        else System.out.println(number);
    }

    // Task 7
    public static void task7() {
        int number = readInt("Введите число от 0 до 20: ");
        if (number < 0 || number > 20) {
            System.out.println("Число должно быть от 0 до 20.");
            return;
        }
        long result = 1;
        for (int i = 1; i <= number; i++) result = result * i;
        System.out.println("Факториал: " + result);
    }

    // Task 8
    public static void task8() {
        int start = readInt("Начало диапазона: ");
        int end = readInt("Конец диапазона: ");
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        for (int number = start; number <= end; number++) {
            if (number < 2) continue;
            boolean prime = true;
            for (int d = 2; d < number; d++) {
                if (number % d == 0) prime = false;
            }
            if (prime) System.out.print(number + " ");
        }
        System.out.println();
    }

    // Task 9
    public static void task9() {
        int size = readInt("Размер массива: ");
        int[] numbers = new int[size];
        int sum = 0;
        for (int i = 0; i < size; i++) {
            numbers[i] = readInt("Элемент: ");
            sum = sum + numbers[i];
        }
        System.out.println("Массив: " + Arrays.toString(numbers));
        System.out.println("Сумма: " + sum);
        System.out.println("Среднее: " + (double) sum / size);
    }

    // Task 10
    public static void task10() {
        int size = readInt("Размер массива: ");
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) numbers[i] = readInt("Элемент: ");
        int find = readInt("Какое число найти: ");
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (numbers[i] == find) count++;
        }
        System.out.println("Количество: " + count);
    }

    // Task 11
    public static int sumRange(int a, int b) {
        int sum = 0;
        for (int i = a; i <= b; i++) sum = sum + i;
        return sum;
    }

    public static void task11() {
        int a = readInt("Начало диапазона: ");
        int b = readInt("Конец диапазона: ");
        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }
        System.out.println("Сумма: " + sumRange(a, b));
    }

    // Task 12
    public static int[] factorials(int[] numbers) {
        int[] result = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            int fact = 1;
            for (int j = 1; j <= numbers[i]; j++) fact = fact * j;
            result[i] = fact;
        }
        return result;
    }

    public static void task12() {
        int size = readInt("Размер массива: ");
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) numbers[i] = readInt("Число от 0 до 10: ");
        System.out.println("Факториалы: " + Arrays.toString(factorials(numbers)));
    }
}
