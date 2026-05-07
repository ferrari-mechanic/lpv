import java.io.*;      // For input/output streams
import java.net.*;     // For socket programming
import java.util.*;    // For Scanner class

/*
 * =========================================================
 *                TOKEN RING ALGORITHM
 * =========================================================
 * This program simulates the Token Ring Mutual Exclusion
 * Algorithm using sockets in Java.
 *
 * Each process:
 * --------------
 * 1. Runs on a separate port
 * 2. Receives a token
 * 3. Enters Critical Section (CS) if needed
 * 4. Passes token to next process
 *
 * The token circulates continuously in a ring.
 * Only the process holding the token can enter CS.
 * =========================================================
 */

public class TokenRing {

    public static void main(String[] args) throws Exception {

        // =====================================================
        // CHECK COMMAND-LINE ARGUMENTS
        // =====================================================

        /*
         * Expected format:
         *
         * java TokenRing <myPort> <nextPort> <Start(0/1)>
         *
         * Example:
         * java TokenRing 5000 5001 1
         */

        if(args.length < 3) {

            System.out.println(
                "Usage: java TokenRing <myPort> <nextPort> <Start(0/1)>"
            );

            return;
        }

        // =====================================================
        // INITIALIZE VARIABLES
        // =====================================================

        /*
         * myPort:
         * --------
         * Port on which current process listens.
         */
        int myPort = Integer.parseInt(args[0]);

        /*
         * nextPort:
         * ----------
         * Port number of next process in ring.
         */
        int nextPort = Integer.parseInt(args[1]);

        /*
         * start:
         * -------
         * Determines whether this process starts
         * the token circulation.
         *
         * args[2] = 1 → true
         * args[2] = 0 → false
         *
         * Example:
         * boolean start = true if input is 1
         */
        boolean start = Integer.parseInt(args[2]) == 1;

        /*
         * Scanner object for user input.
         */
        Scanner sc = new Scanner(System.in);

        /*
         * Create server socket on myPort.
         *
         * This process will wait for incoming token here.
         */
        ServerSocket server = new ServerSocket(myPort);

        // =====================================================
        // START TOKEN (ONLY FOR FIRST PROCESS)
        // =====================================================

        /*
         * If this process is the starter process,
         * immediately send the token to next process.
         */
        if(start) {

            sendToken(nextPort);
        }

        // =====================================================
        // MAIN LOOP
        // =====================================================

        /*
         * Infinite loop to continuously receive and pass token.
         */
        while(true) {

            // =================================================
            // ACCEPT CONNECTION FROM PREVIOUS PROCESS
            // =================================================

            /*
             * accept() waits until another process connects.
             */
            Socket socket = server.accept();

            /*
             * BufferedReader reads incoming message
             * from connected process.
             */
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            /*
             * Read token message.
             */
            String msg = in.readLine();

            // =================================================
            // TOKEN RECEIVED
            // =================================================

            /*
             * Check whether received message is TOKEN.
             */
            if("TOKEN".equals(msg)) {

                System.out.println(
                    "Token received on port: " + myPort
                );

                // =============================================
                // ASK USER WHETHER TO ENTER CRITICAL SECTION
                // =============================================

                System.out.println(
                    "Want to enter CS(1/0)? "
                );

                int req = sc.nextInt();

                /*
                 * If user enters 1,
                 * process enters Critical Section.
                 */
                if(req == 1) {

                    System.out.println("Entering CS");

                    /*
                     * Simulate Critical Section execution.
                     */
                    Thread.sleep(500);

                    System.out.println("Exiting CS");
                }

                // =============================================
                // PASS TOKEN TO NEXT PROCESS
                // =============================================

                sendToken(nextPort);
            }

            /*
             * Close socket after communication.
             *
             * Important:
             * Always close sockets to avoid
             * resource leakage.
             */
            socket.close();
        }
    }

    // =========================================================
    // FUNCTION TO SEND TOKEN
    // =========================================================

    /*
     * sendToken()
     * -----------
     * Sends TOKEN message to next process in ring.
     */
    static void sendToken(int port) throws Exception {

        /*
         * Create client socket connection
         * to next process.
         */
        Socket socket = new Socket("localhost", port);

        /*
         * PrintWriter sends message through socket.
         *
         * true enables auto-flush.
         */
        PrintWriter out = new PrintWriter(
            socket.getOutputStream(),
            true
        );

        /*
         * Send TOKEN message.
         */
        out.println("TOKEN");

        /*
         * Display confirmation message.
         */
        System.out.println(
            "Token sent to : " + port
        );

        /*
         * Close socket after sending token.
         */
        socket.close();
    }
}

/*
 * =========================================================
 *                CODE EXPLANATION SUMMARY
 * =========================================================
 *
 * 1. Token Ring Algorithm:
 *    ---------------------
 *    Used for Mutual Exclusion in distributed systems.
 *
 *    Only the process holding the TOKEN can
 *    enter the Critical Section (CS).
 *
 * ---------------------------------------------------------
 *
 * 2. Working:
 *    --------
 *    a) One process starts with token
 *    b) Token is passed in circular order
 *    c) Process enters CS only when token arrives
 *    d) After CS execution, token is forwarded
 *
 * ---------------------------------------------------------
 *
 * 3. Important Components:
 *    ---------------------
 *    - ServerSocket:
 *         Waits for incoming token.
 *
 *    - Socket:
 *         Connects to next process.
 *
 *    - BufferedReader:
 *         Reads incoming token message.
 *
 *    - PrintWriter:
 *         Sends token message.
 *
 * ---------------------------------------------------------
 *
 * 4. Critical Section:
 *    -----------------
 *    Protected section where shared resource
 *    is accessed safely.
 *
 * ---------------------------------------------------------
 *
 * 5. Why close sockets?
 *    ------------------
 *    Prevents resource leakage and connection issues.
 *
 * ---------------------------------------------------------
 *
 * 6. Example Execution:
 *    ------------------
 *
 *    Process 1 → receives token
 *    Process 1 → enters CS
 *    Process 1 → exits CS
 *    Process 1 → sends token to Process 2
 *
 *    Process 2 repeats same process...
 *
 * =========================================================
 */