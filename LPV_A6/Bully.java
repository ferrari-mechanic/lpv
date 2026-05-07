import java.util.*;

public class Bully {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== INPUT SECTION =====

        // Ask user for total number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        // Array to store process IDs
        int[] processes = new int[n];

        // Take process IDs as input
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            processes[i] = sc.nextInt();
        }

        // Process that starts the election
        System.out.print("Enter process initiating election: ");
        int initiator = sc.nextInt();


        // ===== INITIALIZATION =====

        // Variable to store highest active process
        int leader = -1;

        System.out.println("\n--- Election Process (Bully Algorithm) ---");


        // ===== ELECTION PHASE =====

        // Check all processes
        for (int i = 0; i < n; i++) {

            // Only higher-ID processes can become coordinator
            if (processes[i] > initiator) {

                // Election message sent by initiator
                System.out.println("Process " + initiator + " → ELECTION → " + processes[i]);

                // Higher process replies OK
                System.out.println("Process " + processes[i] + " → OK → " + initiator);

                // Store highest responding process
                leader = Math.max(leader, processes[i]);
            }
        }


        // ===== LEADER SELECTION =====

        // If no higher process exists,
        // initiator itself becomes leader
        if (leader == -1) {
            leader = initiator;
        }


        // ===== COORDINATOR ANNOUNCEMENT =====

        // Final coordinator announcement
        System.out.println("\nProcess " + leader + " becomes COORDINATOR");

        // Coordinator informs all other processes
        for (int i = 0; i < n; i++) {

            if (processes[i] != leader) {

                System.out.println("Process " + leader + " → COORDINATOR → " + processes[i]);
            }
        }

        // Close scanner object
        sc.close();
    }
}


/*
========================================
EXPLANATION OF BULLY ALGORITHM
========================================

1. Every process in the system has a unique ID.

2. When the coordinator (leader) fails,
   a process starts an election.

3. The initiator sends ELECTION messages
   to all processes with higher IDs.

4. Higher-ID processes respond with OK.

5. Among all responding processes,
   the one with the highest ID becomes
   the new coordinator.

6. The new coordinator sends a
   COORDINATOR message to all processes.

========================================
EXAMPLE
========================================

Processes: 1 2 3 4 5
Initiator: 2

Election messages:
2 → 3
2 → 4
2 → 5

Higher processes reply OK.

Highest process = 5

So, process 5 becomes coordinator.

========================================
TIME COMPLEXITY
========================================

Worst Case: O(n)

because election messages may be sent
to all higher processes.

========================================
*/