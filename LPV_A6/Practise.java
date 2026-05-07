import java.util.*;

public class Practise {

    // ===== RECURSIVE ELECTION METHOD =====
    static int election(int initiator, int[] processes) {

        // Assume current initiator as leader initially
        int leader = initiator;

        // Check all processes
        for (int i = 0; i < processes.length; i++) {

            // Only higher-ID processes participate
            if (processes[i] > initiator) {

                // Send election message
                System.out.println("Process " + initiator +
                        " → ELECTION → " + processes[i]);

                // Higher process sends OK reply
                System.out.println("Process " + processes[i] +
                        " → OK → " + initiator);

                // Recursive call:
                // Higher process now starts election
                leader = election(processes[i], processes);
            }
        }

        // Return highest process ID found
        return leader;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== INPUT SECTION =====

        // Number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        // Array to store process IDs
        int[] processes = new int[n];

        // Input process IDs
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            processes[i] = sc.nextInt();
        }

        // Sort process IDs in ascending order
        Arrays.sort(processes);

        // Process that initiates election
        System.out.print("Enter process initiating election: ");
        int initiator = sc.nextInt();

        System.out.println("\n--- Election Process (Recursive Bully Algorithm) ---");

        // ===== START RECURSIVE ELECTION =====

        // Find coordinator recursively
        int leader = election(initiator, processes);

        // ===== COORDINATOR ANNOUNCEMENT =====

        // Final coordinator
        System.out.println("\nProcess " + leader + " becomes COORDINATOR");

        // Coordinator informs all other processes
        for (int i = 0; i < n; i++) {

            if (processes[i] != leader) {

                System.out.println("Process " + leader +
                        " → COORDINATOR → " + processes[i]);
            }
        }

        // Close scanner
        sc.close();
    }
}


/*
========================================
EXPLANATION OF RECURSIVE BULLY ALGORITHM
========================================

1. Every process has a unique ID.

2. When the coordinator fails,
   one process starts the election.

3. The initiator sends ELECTION
   messages to all higher-ID processes.

4. Higher-ID processes respond with OK.

5. After responding, the higher process
   itself starts another election
   recursively.

6. This continues until the highest-ID
   process is reached.

7. The highest-ID process becomes
   the new coordinator.

8. The coordinator sends a
   COORDINATOR message to all processes.

========================================
HOW RECURSION WORKS
========================================

Suppose processes are:
1 2 3 4 5

Initiator = 2

Step 1:
2 → ELECTION → 3

Step 2:
3 starts election recursively
3 → ELECTION → 4

Step 3:
4 starts election recursively
4 → ELECTION → 5

Step 4:
5 has no higher process,
so 5 becomes coordinator.

========================================
ADVANTAGE OF RECURSION
========================================

- Mimics actual Bully Algorithm flow.
- Cleaner and easier to understand.
- Automatically reaches highest process.

========================================
TIME COMPLEXITY
========================================

Worst Case: O(n²)

because recursive elections may occur
for multiple higher processes.

========================================
*/