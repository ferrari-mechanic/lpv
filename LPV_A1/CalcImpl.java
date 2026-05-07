import java.rmi.*;              // Import RMI package
import java.rmi.server.*;       // Import server-side RMI classes

/*
 * =========================================================
 *              IMPLEMENTATION CLASS (SERVER SIDE)
 * =========================================================
 * This class contains the actual business logic of the
 * remote methods declared in CalcInterface.
 *
 * It extends UnicastRemoteObject so that the object can
 * be accessed remotely by clients.
 *
 * 👉 ONLY THIS FILE'S LOGIC CHANGES for most practicals.
 * =========================================================
 */

public class CalcImpl extends UnicastRemoteObject
                      implements CalcInterface {

    /*
     * Constructor
     * -----------
     * Must throw RemoteException because remote objects
     * may encounter network-related issues.
     */
    public CalcImpl() throws RemoteException {}

    // =====================================================
    // DEFAULT METHOD (FOR 2-NUMBER OPERATIONS)
    // =====================================================

    /*
     * operation(double a, double b)
     * -----------------------------
     * This remote method receives two numbers from the
     * client, processes them on the server, and returns
     * the result.
     */
    public double operation(double a, double b)
            throws RemoteException {

        /*
         * Displays which thread handled the request.
         * Useful for demonstrating multi-threading.
         */
        System.out.println(
            "Handled by: " + Thread.currentThread().getName()
        );

        /*
         * =================================================
         * CURRENT OPERATION:
         * =================================================
         * 1.1 ADDITION
         *
         * Returns the sum of two numbers.
         */
        return a + b;

        /*
         * =================================================
         * 🔁 CHANGE THIS RETURN STATEMENT FOR:
         * =================================================
         *
         * -------------------------------------------------
         * 1.2 Multiplication
         * -------------------------------------------------
         * return a * b;
         *
         * -------------------------------------------------
         * 1.3 Division
         * -------------------------------------------------
         * return a / b;
         *
         * -------------------------------------------------
         * 1.4 Subtraction
         * -------------------------------------------------
         * return a - b;
         *
         * -------------------------------------------------
         * 1.5 Power
         * -------------------------------------------------
         * Math.pow(a, b) returns a raised to power b.
         *
         * return Math.pow(a, b);
         *
         * -------------------------------------------------
         * 1.6 Celsius → Fahrenheit Conversion
         * -------------------------------------------------
         * Formula:
         * Fahrenheit = (Celsius × 9/5) + 32
         *
         * return (a * 9/5) + 32;
         *
         * -------------------------------------------------
         * 1.7 Miles → Kilometer Conversion
         * -------------------------------------------------
         * 1 mile = 1.609 kilometers
         *
         * return a * 1.609;
         */
    }

    /*
     * =====================================================
     * 🔁 ADDITIONAL METHODS FOR OTHER PRACTICALS
     * =====================================================
     *
     * Uncomment and add the required method depending
     * on the experiment/question.
     */

    /*
     * -----------------------------------------------------
     * 1.8 Echo Program
     * -----------------------------------------------------
     * Receives a string and returns a greeting message.
     *
     * Example:
     *
     * public String operation(String name)
     *         throws RemoteException {
     *
     *     return "Hello " + name;
     * }
     */

    /*
     * -----------------------------------------------------
     * 1.9 Compare Strings
     * -----------------------------------------------------
     * Compares two strings lexicographically and
     * returns the larger string.
     *
     * compareTo():
     * > 0  → first string is greater
     * < 0  → second string is greater
     * = 0  → both are equal
     *
     * Example:
     *
     * public String operation(String a, String b)
     *         throws RemoteException {
     *
     *     return (a.compareTo(b) > 0) ? a : b;
     * }
     */

    /*
     * -----------------------------------------------------
     * 1.10 Count Vowels
     * -----------------------------------------------------
     * Counts total vowels present in a string.
     *
     * toLowerCase() converts string to lowercase.
     * toCharArray() converts string into character array.
     *
     * Example:
     *
     * public int operation(String str)
     *         throws RemoteException {
     *
     *     int count = 0;
     *
     *     for(char c : str.toLowerCase().toCharArray()) {
     *
     *         if("aeiou".indexOf(c) != -1)
     *             count++;
     *     }
     *
     *     return count;
     * }
     */

    /*
     * -----------------------------------------------------
     * 1.11 Factorial
     * -----------------------------------------------------
     * Calculates factorial of a number.
     *
     * Formula:
     * n! = 1 × 2 × 3 × ... × n
     *
     * Example:
     *
     * public int operation(int n)
     *         throws RemoteException {
     *
     *     int fact = 1;
     *
     *     for(int i = 1; i <= n; i++)
     *         fact *= i;
     *
     *     return fact;
     * }
     */
}