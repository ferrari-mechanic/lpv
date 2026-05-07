import java.util.*;

public class TokenRing1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int token = 0; // initial token holder
        int choice = 1;

        while (choice == 1) {

            // ONE FULL CYCLE OF TOKEN
            for (int i = 0; i < n; i++) {

                System.out.println("\nToken at Process " + token);

                System.out.print("Process " + token + " wants to enter CS? (1/0): ");
                int request = sc.nextInt();

                if (request == 1) {
                    System.out.println("Process " + token + " ENTERING Critical Section");
                    System.out.println("Process " + token + " EXITING Critical Section");
                }

                // pass token to next process
                token = (token + 1) % n;
            }

            // 🔴 EXIT OPTION (after one full round)
            System.out.print("\nDo you want another cycle? (1 = Yes / 0 = No): ");
            choice = sc.nextInt();
        }

        System.out.println("Token Ring Simulation Ended");
    }
}