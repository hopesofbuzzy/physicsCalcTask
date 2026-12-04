package ru.urfu.student.project.app;

import java.util.InputMismatchException;
import java.util.Scanner;

// Чтение и валидация данных.
public class Reader {
    static Scanner scanner = new Scanner(System.in);

    public static int readInt() {
        while (true) {
            try {
                System.out.print("<Команда -> ");
                int num = Integer.parseInt(scanner.nextLine());
                return num;
            } catch (NumberFormatException e) {
                System.out.println("! Введите целое число!");
            }
        }
    }

    public static int[] readMultipleInts() {
        while (true) {
            try {
                System.out.print("<Выбор -> ");
                String[] nums = scanner.nextLine().split(" ");
                int[] result = new int[nums.length];
                for (int i = 0; i < nums.length; i++) {
                    result[i] = Integer.parseInt(nums[i]);
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println("! Ведите целые числа через пробел!");
            }
        }
    }

    public static double[] readMultipleDoubles(int n) {
        System.out.printf("\nВведите n=%d вещественных чисел через пробел: ", n);
        while (true) {
            try {
                String[] nums = scanner.nextLine().split(" ");
                if (nums.length != n) {
                    throw new InputMismatchException("Ошибка! Введите " + n + " чисел");
                }

                double[] result = new double[nums.length];
                for (int i = 0; i < nums.length; i++) {
                    result[i] = Double.parseDouble(nums[i]);
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println("! Введите числа!");
            } catch (InputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static double[][] readGroupedDoubles(int n_groups, int n_doubles) {
        double[][] result = new double[n_groups][n_doubles];
        for (int i = 0; i < n_groups; i++) {
            result[i] = readMultipleDoubles(n_doubles);
        }
        return result;
    }
}