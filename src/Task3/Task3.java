package Task3;

/**
 * Задан массив целых чисел: [1, 2, 3, 4, 5, 6, 7, 8, 9,10]
 * необходимо написать программу, которая выведет в консоль все чётные числа.
 */

public class Task3 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        printArrayEven(array);

    }

    public static void printArrayEven (int[] arr){
        int[] ar = arr;

        for (int i = 0; i < ar.length; i++) {
            if (ar[i] % 2 == 0) {
                System.out.println(ar[i]);
            }
        }
    }
}
