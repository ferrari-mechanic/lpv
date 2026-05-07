import java.rmi.*;   // Import Java RMI package for remote method calling

/*
 * =========================================================
 *                CLIENT CLASS (MULTI-THREADED)
 * =========================================================
 * This client connects to the remote RMI server and calls
 * methods defined in the remote interface (CalcInterface).
 *
 * Multiple threads are used so that many clients can
 * access the server simultaneously.
 *
 * 👉 Change input values depending on the experiment/question.
 * =========================================================
 */

/*
 * ClientThread class
 * ------------------
 * Each object of this class acts like a separate client.
 * Since it extends Thread, multiple clients can run in
 * parallel (multi-threading).
 */
class ClientThread extends Thread {

    /*
     * run() method
     * ------------
     * This method is executed whenever a thread starts.
     */
    public void run() {

        try {

            /*
             * Naming.lookup()
             * ----------------
             * Connects to the RMI Registry running on localhost.
             *
             * "CalcService" is the name used while binding
             * the remote object on the server side.
             */
            CalcInterface obj =
                (CalcInterface) Naming.lookup("rmi://localhost/CalcService");

            // =====================================================
            // DEFAULT INPUT VALUES (for numeric operations)
            // =====================================================

            double a = 10;   // First number
            double b = 5;    // Second number

            /*
             * Calls remote method operation(a, b)
             * The actual execution happens on the server.
             */
            double result = obj.operation(a, b);

            /*
             * Display result along with thread name
             * Thread.currentThread().getName()
             * gives names like Thread-0, Thread-1, etc.
             */
            System.out.println(
                Thread.currentThread().getName()
                + " → Result: " + result
            );

            /*
             * =====================================================
             * 🔁 CHANGE INPUT + METHOD CALLS FOR DIFFERENT PROGRAMS
             * =====================================================
             *
             * Depending on your experiment, uncomment and use
             * the required method call.
             */

            /*
             * -----------------------------------------------------
             * 1.8 Echo Program
             * -----------------------------------------------------
             * Sends a string to server and receives same string.
             *
             * Example:
             *
             * String result = obj.operation("Raj");
             * System.out.println(result);
             */

            /*
             * -----------------------------------------------------
             * 1.9 Compare Strings
             * -----------------------------------------------------
             * Compares two strings lexicographically.
             *
             * Example:
             *
             * String result = obj.operation("Apple", "Banana");
             * System.out.println(result);
             */

            /*
             * -----------------------------------------------------
             * 1.10 Count Vowels
             * -----------------------------------------------------
             * Counts vowels present in a string.
             *
             * Example:
             *
             * int result = obj.operation("education");
             * System.out.println(result);
             */

            /*
             * -----------------------------------------------------
             * 1.11 Factorial
             * -----------------------------------------------------
             * Calculates factorial of a number.
             *
             * Example:
             *
             * int result = obj.operation(5);
             * System.out.println(result);
             */

        } catch (Exception e) {

            /*
             * Handles all exceptions such as:
             * - Server not running
             * - RMI registry not found
             * - Remote method errors
             */
            System.out.println(e);
        }
    }
}

/*
 * =========================================================
 *                 MAIN CLIENT CLASS
 * =========================================================
 */
public class CalcClient {

    /*
     * main() method
     * --------------
     * Program execution starts here.
     */
    public static void main(String[] args) {

        /*
         * 🔥 Multi-threading Section
         * --------------------------
         * Creates 5 client threads.
         *
         * Each thread independently connects to the
         * RMI server and performs the operation.
         *
         * This demonstrates concurrent client access
         * (extra marks concept).
         */
        for (int i = 0; i < 5; i++) {

            // Create and start a new client thread
            new ClientThread().start();
        }
    }
}