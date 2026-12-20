package module02part1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("МОДУЛЬ 2, ЧАСТЬ 1");
            System.out.println("1 - Человек");
            System.out.println("2 - Город");
            System.out.println("3 - Страна");
            System.out.println("4 - Дроби");
            System.out.println("0 - Выход");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите номер задания цифрами.");
                continue;
            }

            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1:
                    Person person = new Person();
                    person.input(input);
                    person.output();
                    break;

                case 2:
                    City city = new City();
                    city.input(input);
                    city.output();
                    break;

                case 3:
                    Country country = new Country();
                    country.input(input);
                    country.output();
                    break;

                case 4:
                    Fraction first = new Fraction();
                    Fraction second = new Fraction();

                    System.out.println("Первая дробь:");
                    first.input(input);

                    System.out.println("Вторая дробь:");
                    second.input(input);

                    System.out.println("Первая дробь: " + first);
                    System.out.println("Вторая дробь: " + second);
                    System.out.println("Сложение: " + first.add(second));
                    System.out.println("Вычитание: " + first.subtract(second));
                    System.out.println("Умножение: " + first.multiply(second));

                    if (second.getNumerator() == 0) {
                        System.out.println("На ноль делить нельзя.");
                    } else {
                        System.out.println("Деление: " + first.divide(second));
                    }
                    break;

                default:
                    System.out.println("Такого задания нет.");
            }
        }

        input.close();
        System.out.println("Программа завершена.");
    }
}
