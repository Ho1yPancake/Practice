package module02part1;

import java.util.Scanner;

public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction() {
        numerator = 0;
        denominator = 1;
    }

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть нулём.");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    // Task 4: ввод дроби.
    public void input(Scanner scanner) {
        System.out.print("Введите числитель: ");
        numerator = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите знаменатель: ");
        denominator = Integer.parseInt(scanner.nextLine());
        while (denominator == 0) {
            System.out.println("Знаменатель не может быть нулём.");
            System.out.print("Введите знаменатель ещё раз: ");
            denominator = Integer.parseInt(scanner.nextLine());
        }
    }

    public Fraction add(Fraction other) {
        int n = numerator * other.denominator + other.numerator * denominator;
        int d = denominator * other.denominator;
        return new Fraction(n, d);
    }

    public Fraction subtract(Fraction other) {
        int n = numerator * other.denominator - other.numerator * denominator;
        int d = denominator * other.denominator;
        return new Fraction(n, d);
    }

    public Fraction multiply(Fraction other) {
        return new Fraction(numerator * other.numerator, denominator * other.denominator);
    }

    public Fraction divide(Fraction other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("На ноль делить нельзя.");
        }
        return new Fraction(numerator * other.denominator, denominator * other.numerator);
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть нулём.");
        }
        this.denominator = denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
