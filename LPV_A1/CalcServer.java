import java.rmi.*;                         // Import Java RMI package
import java.rmi.registry.LocateRegistry;  // Import RMI Registry class

/*
 * =========================================================
 *                     SERVER CLASS
 * =========================================================
 * This class starts the RMI server and registers the
 * remote object with the RMI Registry.
 *
 * 👉 SAME for ALL practicals/questions.
 * Only the implementation logic changes in CalcImpl.java
 * =========================================================
 */

public class CalcServer {

    /*
     * main() method
     * --------------
     * Program execution starts here.
     */
    public static void main(String[] args) {

        try {

            /*
             * Create object of implementation class.
             *
             * CalcImpl contains the actual logic of
             * all remote methods.
             */
            CalcImpl obj = new CalcImpl();

            /*
             * Create RMI Registry on port 1099.
             *
             * 1099 is the default RMI registry port.
             *
             * The registry acts like a directory where
             * remote objects are stored and accessed
             * by clients.
             */
            LocateRegistry.createRegistry(1099);

            /*
             * Bind the remote object with a name.
             *
             * "CalcService" is the service name that
             * clients will use to connect to this server.
             *
             * rebind():
             * Replaces old binding if it already exists.
             */
            Naming.rebind("rmi://localhost/CalcService", obj);

            /*
             * Display success message after server starts.
             */
            System.out.println("Server Ready...");

        } catch (Exception e) {

            /*
             * Handles exceptions such as:
             * - Port already in use
             * - Remote object errors
             * - Registry creation failure
             */
            System.out.println(e);
        }
    }
}