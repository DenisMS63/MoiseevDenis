package Task2;

import java.util.Scanner;

/**
 * Написать программу, которая принимает на вход две строки (a и b) и сравнивает их.
 * В результате сравнения в консоль должно быть выведено одно из сообщений:
 * "Строки неидентичны" или "Строки идентичны"
 */

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите текст для сравнения 1: ");
        String str = scanner.nextLine();

        System.out.print("Введите текст для сравнения 2: ");
        String str2 = scanner.nextLine();

        String res1 = stringComparisonIgnoreCase(str, str2);
        System.out.println(res1);

        String res2 = stringComparisonSimple(str, str2);
        System.out.println(res2);

        scanner.close();
    }

    public static String stringComparisonIgnoreCase (String s1, String s2){
        if (s1.equalsIgnoreCase(s2)) return "Строки идентичны (без учета регистра)";
        return "Строки неидентичные (без учета регистра)";
    }
    public static String stringComparisonSimple(String s1, String s2){
        if (s1.equals(s2)) return "Строки идентичны (с учетом регистра)";
        return "Строки неидентичные (с учетом регистра)";
    }
}
