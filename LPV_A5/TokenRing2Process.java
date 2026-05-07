import java.io.*;
import java.net.*;
import java.util.*;

public class TokenRing2Process {

    public static void main(String[] args) throws Exception {

        if (args.length < 3) {
            System.out.println("Usage: java TokenRing2Process <myPort> <nextPort> <start(0/1)>");
            return;
        }

        int myPort = Integer.parseInt(args[0]);
        int nextPort = Integer.parseInt(args[1]);
        boolean start = Integer.parseInt(args[2]) == 1;

        ServerSocket server = new ServerSocket(myPort);
        Scanner sc = new Scanner(System.in);

        System.out.println("Process running on port " + myPort);

        // Start token if chosen
        if (start) {
            sendToken(nextPort);
        }

        while (true) {
            Socket socket = server.accept();

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String msg = in.readLine();

            if ("TOKEN".equals(msg)) {

                System.out.println("\nToken received at " + myPort);

                System.out.print("Enter CS? (1/0): ");
                int req = sc.nextInt();

                if (req == 1) {
                     System.out.println("ENTERING CS");
                    Thread.sleep(500);
                    System.out.println("EXITING CS");
                }

                sendToken(nextPort);
            }

            socket.close();
        }
    }

    static void sendToken(int port) throws Exception {
        Socket socket = new Socket("localhost", port);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println("TOKEN");

        System.out.println("Token sent to " + port);

        socket.close();
    }
}