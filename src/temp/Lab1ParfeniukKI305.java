package temp;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Клас Lab1ParfeniukKI305 реалізує лабораторну роботу №1
 */
public class Lab1ParfeniukKI305 {
    /**
     * Class Lab1ParfeniukKI305 implements laboratory work No. 1
     *
     * @param args arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Enter size of matrix
        System.out.println("Введіть розмір матриці: ");
        int row = sc.nextInt();

        // Enter matrix symbol
        System.out.println("Введіть символ заповнювач: ");
        String symbol = sc.next();

        // Validation
        if (symbol.length() != 1) {
            System.out.println("Введіть коректний символ заповнювач");
            return;
        }

        String[][] arr = createLengthOfEachSubArr(row);
        String fileName = "Lab1.txt";

        // Running business logic to generate a toothed array (output to the console and write to a file)
        try {
            printMatrix(arr, symbol, row, fileName);
        } catch (IOException e) {
            // Handling errors while writing to a file
            throw new RuntimeException("Сталася помилка під час запису в файл: " + e.getMessage());
        }
    }

    /**
     * Method that generates a jagged array (outputs to the console and writes to a file)
     *
     * @param arr    array
     * @param symbol array filler character
     * @param row    size of array
     * @param file   file name
     * @throws IOException error handler for file writing process
     */
    public static void printMatrix(String[][] arr, String symbol, int row, String file) throws IOException {
        System.out.println("Результат матриці: ");

        try (FileWriter writer = new FileWriter(file)) {
            // Logic for forming a jagged array by variant

            int mid = row / 2;

            for (int i = 0; i < row; i++) {
                int indexJ = 0;

                for (int j = 0; j < row; j++) {
                    if ((i + j >= mid) && (j - i <= mid) && (i - j <= mid) && (i + j <= (3 * mid))) {
                        arr[i][indexJ] = symbol;

                        // Output to the console and writing to a file
                        writer.write(arr[i][indexJ] + " ");
                        System.out.print(arr[i][indexJ] + " ");

                        indexJ++;
                    } else {
                        writer.write("  ");
                        System.out.print("  ");
                    }
                }
                System.out.println();
                writer.write("\n");
            }

            writer.flush();
        }
    }


    /**
     * A method that finds the length for each subarray
     *
     * @param row size of array
     * @return String[][]
     */
    public static String[][] createLengthOfEachSubArr(int row) {
        String[][] arr = new String[row][];

        int mid = row / 2;

        for (int i = 0; i < row; i++) {
            int length = 0;

            for (int j = 0; j < row; j++) {
                if ((i + j >= mid) && (j - i <= mid) && (i - j <= mid) && (i + j <= (3 * mid))) {
                    length++;
                }
            }

            arr[i] = new String[length];
        }

        return arr;
    }
}
