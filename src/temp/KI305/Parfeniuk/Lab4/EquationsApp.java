package temp.KI305.Parfeniuk.Lab4;

import java.util.Scanner;
import java.io.*;
import static java.lang.System.out;

/**
 * Class <code>EquationsApp</code> implements driver for {@link Equations} class.
 * Program calculates the value of expression y = ctg(x) / (sin(2x) + 4cos(x))
 * and writes the result to a file.
 */
public class EquationsApp {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            out.print("Enter X (in degrees): ");
            double x = in.nextDouble();

            Equations eq = new Equations();
            double result = eq.calculate(x);
            out.println("Calculated result: " + result);

            // Створюємо об’єкт для роботи з файлами
            ResultStorage storage = new ResultStorage();

            // Записуємо результат у текстовий файл
            String textFile = "result.txt";
            storage.writeText(textFile, result);
            out.println("Result successfully written to text file: " + textFile);

            // Читаємо результат із текстового файлу
            double fromText = storage.readText(textFile);
            out.println("Read from text file: " + fromText);

            // Записуємо результат у бінарний файл
            String binaryFile = "result.bin";
            storage.writeBinary(binaryFile, result);
            out.println("Result successfully written to binary file: " + binaryFile);

            // Читаємо результат із бінарного файлу
            double fromBinary = storage.readBinary(binaryFile);
            out.println("Read from binary file: " + fromBinary);

        } catch (CalcException ex) {
            out.println(ex.getMessage());
        } catch (IOException ex) {
            out.println("File error: " + ex.getMessage());
        } finally {
            in.close();
        }
    }
}

/**
 * Class <code>CalcException</code> refines {@link ArithmeticException}
 * for custom handling of mathematical calculation errors.
 */
class CalcException extends ArithmeticException {
    public CalcException() {}
    public CalcException(String cause) {
        super(cause);
    }
}

/**
 * Class <code>Equations</code> implements method for
 * calculating expression y = ctg(x) / (sin(2x) + 4cos(x)).
 */
class Equations {
    public double calculate(double x) throws CalcException {
        double y;
        double rad = x * Math.PI / 180.0; // convert degrees to radians

        try {
            double denominator = Math.sin(2 * rad) + 4 * Math.cos(rad);
            double ctg = 1.0 / Math.tan(rad);
            y = ctg / denominator;

            if (Double.isNaN(y) || Double.isInfinite(y))
                throw new ArithmeticException();

        } catch (ArithmeticException ex) {
            if (Math.sin(2 * rad) + 4 * Math.cos(rad) == 0)
                throw new CalcException("Exception reason: Division by zero in denominator");
            else if (Math.tan(rad) == 0)
                throw new CalcException("Exception reason: Undefined value of ctg(x)");
            else
                throw new CalcException("Unknown reason during calculation");
        }
        return y;
    }
}

/**
 * Class <code>ResultStorage</code> implements methods
 * for reading and writing results in text and binary formats.
 */
class ResultStorage {

    // Запис результату у текстовий файл
    public void writeText(String fileName, double value) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            out.println(value);
        }
    }

    // Читання результату з текстового файлу
    public double readText(String fileName) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
            String line = in.readLine();
            return Double.parseDouble(line);
        }
    }

    // Запис результату у бінарний файл
    public void writeBinary(String fileName, double value) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(fileName))) {
            out.writeDouble(value);
        }
    }

    // Читання результату з бінарного файлу
    public double readBinary(String fileName) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(fileName))) {
            return in.readDouble();
        }
    }
}
