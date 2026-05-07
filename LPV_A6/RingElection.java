import java.util.*;

public class RingElection {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== INPUT SECTION =====

        // Ask user for total number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        // Array to store process IDs
        int[] processes = new int[n];

        // Input process IDs
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            processes[i] = sc.nextInt();
        }

        // Input initiator index
        // (position of process in array)
        System.out.print("Enter initiator index[0 to n-1]: ");
        int initiator = sc.nextInt();


        // ===== INITIALIZATION =====

        System.out.println("\n--- Election Process (Ring Algorithm) ---");

        // Initially assume initiator as leader
        int leader = processes[initiator];


        // ===== ELECTION MESSAGE PASSING =====

        // Election message moves through the ring
        for (int i = 1; i < n; i++) {

            // Circular traversal using modulo operator
            int index = (initiator + i) % n;

            // Process receives election message
            System.out.println("Process " + processes[index] +
                    " receives ELECTION message");

            // Process forwards message to next process
            System.out.println("Process " + processes[index] +
                    " forwards message");

            // Find highest process ID
            leader = Math.max(leader, processes[index]);
        }


        // ===== LEADER SELECTION =====

        // Highest-ID process becomes coordinator
        System.out.println("\nProcess " + leader +
                " becomes COORDINATOR");


        // ===== COORDINATOR MESSAGE BROADCAST =====

        // Coordinator informs all other processes
        for (int i = 0; i < n; i++) {

            if (processes[i] != leader) {

                System.out.println("Process " + leader +
                        " → COORDINATOR → " + processes[i]);
            }
        }

        // Close scanner object
        sc.close();
    }
}


/*
========================================
EXPLANATION OF RING ALGORITHM
========================================

1. In Ring Algorithm, all processes
   are arranged in a logical ring.

2. Every process knows only its next
   neighboring process.

3. When the coordinator fails,
   one process starts the election.

4. The election message is passed
   around the ring from one process
   to the next.

5. Each process forwards the message
   and includes its process ID.

6. The highest process ID found in
   the ring becomes the new coordinator.

7. After leader selection, the new
   coordinator sends a COORDINATOR
   message to all processes.

========================================
HOW CIRCULAR MOVEMENT WORKS
========================================

This line:

int index = (initiator + i) % n;

helps move through the processes
in circular order.

Example:

Processes:
[1, 2, 3, 4, 5]

Initiator index = 3
(Process ID = 4)

Traversal:

(3 + 1) % 5 = 4  → Process 5
(3 + 2) % 5 = 0  → Process 1
(3 + 3) % 5 = 1  → Process 2
(3 + 4) % 5 = 2  → Process 3

So the message moves in a ring.

========================================
EXAMPLE
========================================

Processes:
1 2 3 4 5

Initiator = Process 2

Election message flow:

2 → 3 → 4 → 5 → 1 → back to 2

Highest process ID = 5

So, process 5 becomes coordinator.

========================================
ADVANTAGES
========================================

- Simple and organized communication.
- No process needs knowledge of all
  other processes.
- Suitable for distributed systems.

========================================
TIME COMPLEXITY
========================================

Worst Case: O(n)

because election message travels
through all processes once.

========================================
*/