package module01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Exercises.setScanner(input);

        while (true) {
            System.out.println();
            System.out.println("МОДУЛЬ 1");
            System.out.println("Введите номер задания от 1 до 12.");
            System.out.println("Введите 0, чтобы выйти.");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число.");
                continue;
            }

            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1:
                    Exercises.task1();
                    break;
                case 2:
                    Exercises.task2();
                    break;
                case 3:
                    Exercises.task3();
                    break;
                case 4:
                    Exercises.task4();
                    break;
                case 5:
                    Exercises.task5();
                    break;
                case 6:
                    Exercises.task6();
                    break;
                case 7:
                    Exercises.task7();
                    break;
                case 8:
                    Exercises.task8();
                    break;
                case 9:
                    Exercises.task9();
                    break;
                case 10:
                    Exercises.task10();
                    break;
                case 11:
                    Exercises.task11();
                    break;
                case 12:
                    Exercises.task12();
                    break;
                default:
                    System.out.println("Такого задания нет.");
            }
        }

        input.close();
        System.out.println("Программа завершена.");
    }
}
