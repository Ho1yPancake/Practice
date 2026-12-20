package module02part3;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("МОДУЛЬ 2, ЧАСТЬ 3");
            System.out.println("Введите номер задания от 1 до 7 или 0 для выхода.");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
                continue;
            }

            if (choice == 0) {
                break;
            }

            if (choice == 1) {
                System.out.print("Первое число: ");
                int a = Integer.parseInt(input.nextLine());
                System.out.print("Второе число: ");
                int b = Integer.parseInt(input.nextLine());
                System.out.print("Третье число: ");
                int c = Integer.parseInt(input.nextLine());
                System.out.println("Максимум: " + GenericExercises.maxOfThree(a, b, c));

            } else if (choice == 2) {
                int[] numbers = new int[5];
                for (int i = 0; i < 5; i++) {
                    System.out.print("Число " + (i + 1) + ": ");
                    numbers[i] = Integer.parseInt(input.nextLine());
                }
                System.out.println("Минимум: " + GenericExercises.minOfFive(
                        numbers[0], numbers[1], numbers[2], numbers[3], numbers[4]));

            } else if (choice >= 3 && choice <= 7) {
                System.out.print("Размер массива: ");
                int n = Integer.parseInt(input.nextLine());

                if (n <= 0 || n > 10000) {
                    System.out.println("Размер должен быть от 1 до 10000.");
                    continue;
                }

                Integer[] numbers = new Integer[n];
                for (int i = 0; i < n; i++) {
                    System.out.print("Элемент " + (i + 1) + ": ");
                    numbers[i] = Integer.parseInt(input.nextLine());
                }

                if (choice == 3) {
                    System.out.println("Среднее значение: " + GenericExercises.average(numbers));
                } else if (choice == 4) {
                    System.out.println("Максимум: " + GenericExercises.maxInArray(numbers));
                } else if (choice == 5) {
                    System.out.println("Минимум: " + GenericExercises.minInArray(numbers));
                } else if (choice == 6) {
                    GenericExercises.sort(numbers);
                    System.out.println("Массив после сортировки: " + Arrays.toString(numbers));
                } else if (choice == 7) {
                    GenericExercises.sort(numbers);
                    System.out.println("Отсортированный массив: " + Arrays.toString(numbers));
                    System.out.print("Число для поиска: ");
                    int key = Integer.parseInt(input.nextLine());
                    System.out.println("Индекс: " + GenericExercises.binarySearch(numbers, key));
                }

            } else {
                System.out.println("Такого задания нет.");
            }
        }

        input.close();
        System.out.println("Программа завершена.");
    }
}
