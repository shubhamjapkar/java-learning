// ============ CHECKED EXCEPTIONS ============
// Checked at COMPILE TIME — the compiler forces you to either
// catch them or declare them with "throws".
// They extend Exception (but NOT RuntimeException).
// Used for recoverable conditions outside the program's control
// (missing file, no network, invalid class name, etc.).
// Examples from the JDK: IOException, SQLException, ClassNotFoundException.

// ============ UNCHECKED EXCEPTIONS ============
// NOT checked at compile time — the compiler does not force
// you to catch or declare them.
// They extend RuntimeException (or are an Error).
// Used for programming bugs that could have been avoided
// (null check missed, bad array index, division by zero, etc.).
// Examples from the JDK: NullPointerException, ArrayIndexOutOfBoundsException,
// ArithmeticException, IllegalArgumentException.

import java.io.FileReader;
import java.io.IOException;

public class CheckedVsUncheckedExample {

    // Checked exception: must be declared with "throws" (or caught)
    static void readFile(String path) throws IOException {
        FileReader reader = new FileReader(path); // throws FileNotFoundException (checked)
        reader.close();
    }

    // Unchecked exception: compiler does not require "throws" or a catch
    static int divide(int a, int b) {
        return a / b; // throws ArithmeticException if b == 0 (unchecked)
    }

    public static void main(String[] args) {
        // --- Checked exception must be handled ---
        try {
            readFile("does-not-exist.txt");
        } catch (IOException e) {
            System.out.println("Checked exception caught: " + e.getMessage());
        }

        // --- Unchecked exception: handling is optional, but still catchable ---
        try {
            System.out.println(divide(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception caught: " + e.getMessage());
        }

        // --- Unchecked exception left uncaught would crash the program ---
        String name = null;
        System.out.println(name.length()); // throws NullPointerException, terminates main
    }
}