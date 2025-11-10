package Task1;

import java.util.Scanner;

/**
 * Написать программу, которая принимает на вход два целых числа (a и b)
 * и совершает с ними следующие действия:
 *
 * 1. сравнивает эти два числа и возвращает результат сравнения путем вывода
 * в консоль одного из вариантов: "a > b", "a < b" или "a = b";
 *
 * 2. совершает с этими числами операции
 * сложения, вычитания, деления и умножения и результат выводит в консоль.
 */
public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число A: ");
        double n = scanner.nextDouble();
        System.out.print("Введите число B: ");
        double n2 = scanner.nextDouble();

        String res = compareNums(n, n2);
        System.out.println("Результат сравнения: " + res);

        double sum = sumNums(n, n2);
        System.out.println("Результат сложения: " + sum);

        double sub = subtractionNums(n, n2);
        System.out.println("Результат вычетания: " + sub);

        double mult = multiplicationNums(n, n2);
        System.out.println("Результат умножения: " + mult);

        if (n2 == 0){
            System.out.println("Деление на ноль невожможно!");
        } else {
            double div = divisionNums(n, n2);
            System.out.println("Результат деления: " + div);
        }

        scanner.close();
    }

    public static String compareNums (double n, double n2){
        if (n > n2) return "A > B";
        if (n < n2) return "A < B";
        return "A = B";
    }
    public static double sumNums (double n, double n2){
        return n + n2;
    }
    public static double subtractionNums (double n, double n2){
        return n - n2;
    }
    public static double multiplicationNums (double n, double n2){
        return n * n2;
    }
    public static double divisionNums (double n, double n2){
        return n / n2;
    }

}
