import java.rmi.*;   // Import Java RMI package

/*
 * =========================================================
 *                  REMOTE INTERFACE
 * =========================================================
 * This interface defines the remote methods that can be
 * called by the client.
 *
 * Both client and server must know this interface.
 *
 * 👉 Used for ALL practicals/questions (1.1 – 1.11)
 *
 * 👉 Only change the method signature when the problem
 * type changes (for example: String input, single input,
 * integer return type, etc.)
 * =========================================================
 */

/*
 * CalcInterface
 * --------------
 * Extends Remote because the methods will be invoked
 * remotely over the network using RMI.
 */
public interface CalcInterface extends Remote {

    // =====================================================
    // DEFAULT METHOD
    // =====================================================

    /*
     * operation(double a, double b)
     * -----------------------------
     * Remote method for operations involving two numbers.
     *
     * Used for:
     * - Addition
     * - Multiplication
     * - Division
     * - Subtraction
     * - Power
     * - Unit conversions
     *
     * throws RemoteException:
     * Required because remote communication may fail due
     * to network-related issues.
     */
    public double operation(double a, double b)
            throws RemoteException;

    /*
     * =====================================================
     * 🔁 CHANGE METHOD SIGNATURE FOR OTHER PRACTICALS
     * =====================================================
     *
     * Uncomment the required method depending on the
     * experiment/question.
     */

    /*
     * -----------------------------------------------------
     * 1.8 Echo Program
     * -----------------------------------------------------
     * Accepts a single string and returns a string.
     *
     * Example:
     *
     * public String operation(String name)
     *         throws RemoteException;
     */

    /*
     * -----------------------------------------------------
     * 1.9 Compare Strings
     * -----------------------------------------------------
     * Accepts two strings and returns one string.
     *
     * Example:
     *
     * public String operation(String a, String b)
     *         throws RemoteException;
     */

    /*
     * -----------------------------------------------------
     * 1.10 Count Vowels
     * -----------------------------------------------------
     * Accepts a string and returns integer count of vowels.
     *
     * Example:
     *
     * public int operation(String str)
     *         throws RemoteException;
     */

    /*
     * -----------------------------------------------------
     * 1.11 Factorial
     * -----------------------------------------------------
     * Accepts a single integer and returns factorial.
     *
     * Example:
     *
     * public int operation(int n)
     *         throws RemoteException;
     */
}