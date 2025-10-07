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

    /**
     * Entry point of the program.
     * Handles user input, file operations, and exceptions.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            out.print("Enter file name: ");
            Scanner in = new Scanner(System.in);
            String fName = in.nextLine();
            PrintWriter fout = new PrintWriter(new File(fName));

            try {
                try {
                    Equations eq = new Equations();
                    out.print("Enter X (in degrees): ");
                    double x = in.nextDouble();
                    double result = eq.calculate(x);
                    fout.print("Result: " + result);
                    out.println("Result successfully written to file!");
                } finally {
                    // This block always executes
                    fout.flush();
                    fout.close();

                    if (in != null) {
                        in.close(); // Close Scanner
                    }
                }
            } catch (CalcException ex) {
                // Handles calculation-related errors
                out.print(ex.getMessage());
            }

        } catch (FileNotFoundException ex) {
            // Handles file errors (e.g., invalid path)
            out.print("Exception reason: Perhaps wrong file path");
        }
    }
}

/**
 * Class <code>CalcException</code> refines {@link ArithmeticException}
 * for custom handling of mathematical calculation errors.
 *
 * @author
 *  Anastasiia Parfeniuk, CompEng
 * @version 1.0
 */
class CalcException extends ArithmeticException {

    /** Default constructor */
    public CalcException() {}

    /**
     * Constructor with detailed message
     * @param cause explanation of the exception cause
     */
    public CalcException(String cause) {
        super(cause);
    }
}

/**
 * Class <code>Equations</code> implements method for
 * calculating expression y = ctg(x) / (sin(2x) + 4cos(x)).
 *
 * @author
 *  Anastasiia Parfeniuk, CompEng
 * @version 1.0
 */
class Equations {

    /**
     * Calculates y = ctg(x) / (sin(2x) + 4cos(x))
     *
     * @param x angle in degrees
     * @return calculated value of expression
     * @throws CalcException if invalid x value or division by zero occurs
     */
    public double calculate(double x) throws CalcException {
        double y;
        double rad = x * Math.PI / 180.0; // convert degrees to radians

        try {
            double denominator = Math.sin(2 * rad) + 4 * Math.cos(rad);
            double ctg = 1.0 / Math.tan(rad);
            y = ctg / denominator;

            // check for invalid results
            if (Double.isNaN(y) || Double.isInfinite(y))
                throw new ArithmeticException();

        } catch (ArithmeticException ex) {
            // specify the cause
            if (Math.sin(2 * rad) + 4 * Math.cos(rad) == 0)
                throw new CalcException("Exception reason: Division by zero in denominator");
            else if (Math.tan(rad) == 0)
                throw new CalcException("Exception reason: Undefined value of ctg(x)");
            else
                throw new CalcException("Unknown reason of the exception during expression calculation");
        }

        return y;
    }
}