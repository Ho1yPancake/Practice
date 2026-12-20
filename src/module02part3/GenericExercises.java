package module02part3;

import java.util.Arrays;

public class GenericExercises {

    // Task 1
    public static <T extends Comparable<T>> T maxOfThree(T a, T b, T c) {
        T max = a;

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    // Task 2
    public static <T extends Comparable<T>> T minOfFive(T a, T b, T c, T d, T e) {
        T min = a;

        if (b.compareTo(min) < 0) {
            min = b;
        }
        if (c.compareTo(min) < 0) {
            min = c;
        }
        if (d.compareTo(min) < 0) {
            min = d;
        }
        if (e.compareTo(min) < 0) {
            min = e;
        }

        return min;
    }

    // Task 3
    public static <T extends Number> double average(T[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Массив пустой.");
        }

        double sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i].doubleValue();
        }

        return sum / arr.length;
    }

    // Task 4
    public static <T extends Comparable<T>> T maxInArray(T[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Массив пустой.");
        }

        T max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }

        return max;
    }

    // Task 5
    public static <T extends Comparable<T>> T minInArray(T[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Массив пустой.");
        }

        T min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(min) < 0) {
                min = arr[i];
            }
        }

        return min;
    }

    // Task 6
    public static <T extends Comparable<T>> void sort(T[] arr) {
        Arrays.sort(arr);
    }

    // Task 7
    public static <T extends Comparable<T>> int binarySearch(T[] arr, T key) {
        // Перед поиском массив должен быть отсортирован.
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int middle = (left + right) / 2;

            if (arr[middle].compareTo(key) == 0) {
                return middle;
            } else if (arr[middle].compareTo(key) < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }
}
