import mpi.*;   // Import MPJ (MPI for Java) package

/*
 * =========================================================
 *                    MPJ TEMPLATE PROGRAM
 * =========================================================
 * This program demonstrates basic MPI operations using MPJ:
 *
 * 1. Scatter   → Distribute data to processes
 * 2. Reduce    → Combine results from all processes
 * 3. Gather    → Collect data from all processes
 *
 * Supported Operations:
 * ---------------------
 * 1 = SUM
 * 2 = MULTIPLICATION
 * 3 = AVERAGE
 * 4 = RECIPROCAL ARRAY
 *
 * =========================================================
 */

public class MPJTemplate {

    public static void main(String[] args) throws Exception {

        /*
         * =====================================================
         * INITIALIZE MPI ENVIRONMENT
         * =====================================================
         * Must be called before using any MPI functions.
         */
        MPI.Init(args);

        /*
         * Rank:
         * -----
         * Unique ID of each process.
         * Example:
         * Process 0, Process 1, Process 2, etc.
         */
        int rank = MPI.COMM_WORLD.Rank();

        /*
         * Size:
         * -----
         * Total number of processes running.
         */
        int size = MPI.COMM_WORLD.Size();

        /*
         * sendData:
         * ----------
         * Array used by root process (rank 0)
         * to send data to all processes.
         */
        int[] sendData = new int[size];

        /*
         * recvData:
         * ----------
         * Each process receives one element
         * from sendData array.
         */
        int[] recvData = new int[1];

        /*
         * =====================================================
         * SELECT OPERATION
         * =====================================================
         *
         * 1 = SUM
         * 2 = MULTIPLICATION
         * 3 = AVERAGE
         * 4 = RECIPROCAL ARRAY
         */
        int operation = 4;

        // =====================================================
        // INPUT SECTION (EXECUTED ONLY BY ROOT PROCESS)
        // =====================================================

        /*
         * rank == 0 means ROOT PROCESS
         * Only root initializes the input array.
         */
        if(rank == 0) {

            System.out.print("Input Array: ");

            /*
             * Fill array with values:
             * 10, 20, 30, 40, ...
             */
            for(int i = 0; i < size; i++) {

                sendData[i] = (i + 1) * 10;

                System.out.print(sendData[i] + " ");
            }

            System.out.println("\n");
        }

        // =====================================================
        // SCATTER OPERATION
        // =====================================================

        /*
         * Scatter distributes one element from sendData
         * to each process.
         *
         * Example:
         * Process 0 → 10
         * Process 1 → 20
         * Process 2 → 30
         * ...
         */

        MPI.COMM_WORLD.Scatter(

            sendData, 0, 1, MPI.INT,   // Source array info

            recvData, 0, 1, MPI.INT,   // Destination array info

            0                          // Root process
        );

        /*
         * Each process prints the value it received.
         */
        System.out.println(
            "Process " + rank +
            " received: " + recvData[0]
        );

        // =====================================================
        // OPERATION 1 → SUM
        // =====================================================

        if(operation == 1) {

            /*
             * Array to store final reduced result.
             * Used only by root process.
             */
            int[] result = new int[1];

            /*
             * Reduce with MPI.SUM
             * -------------------
             * Adds values from all processes.
             */
            MPI.COMM_WORLD.Reduce(

                recvData, 0,     // Local data

                result, 0,       // Final result array

                1,               // Number of elements

                MPI.INT,         // Data type

                MPI.SUM,         // Reduction operation

                0                // Root process
            );

            /*
             * Only root process prints final answer.
             */
            if(rank == 0) {

                System.out.println(
                    "\nFinal Result (Sum) = " + result[0]
                );
            }
        }

        // =====================================================
        // OPERATION 2 → MULTIPLICATION
        // =====================================================

        else if(operation == 2) {

            int[] result = new int[1];

            /*
             * Reduce with MPI.PROD
             * --------------------
             * Multiplies all received values.
             */
            MPI.COMM_WORLD.Reduce(

                recvData, 0,

                result, 0,

                1,

                MPI.INT,

                MPI.PROD,

                0
            );

            if(rank == 0) {

                System.out.println(
                    "\nFinal Result (Multiplication) = "
                    + result[0]
                );
            }
        }

        // =====================================================
        // OPERATION 3 → AVERAGE
        // =====================================================

        else if(operation == 3) {

            int[] result = new int[1];

            /*
             * First calculate total sum using Reduce.
             */
            MPI.COMM_WORLD.Reduce(

                recvData, 0,

                result, 0,

                1,

                MPI.INT,

                MPI.SUM,

                0
            );

            /*
             * Root process calculates average.
             */
            if(rank == 0) {

                double avg =
                    (double) result[0] / size;

                System.out.println(
                    "\nFinal Result (Average) = "
                    + avg
                );
            }
        }

        // =====================================================
        // OPERATION 4 → RECIPROCAL ARRAY
        // =====================================================

        else if(operation == 4) {

            /*
             * local:
             * ------
             * Stores reciprocal value for each process.
             */
            double[] local = new double[1];

            /*
             * gathered:
             * ----------
             * Root process collects reciprocal values
             * from all processes.
             */
            double[] gathered = new double[size];

            /*
             * Calculate reciprocal.
             *
             * Example:
             * 10 → 0.1
             * 20 → 0.05
             */
            local[0] = 1.0 / recvData[0];

            /*
             * Gather operation
             * ----------------
             * Collects reciprocal values from all
             * processes into gathered[] array.
             */
            MPI.COMM_WORLD.Gather(

                local, 0, 1, MPI.DOUBLE,

                gathered, 0, 1, MPI.DOUBLE,

                0
            );

            /*
             * Root process prints final reciprocal array.
             */
            if(rank == 0) {

                System.out.print(
                    "\nFinal Result (Reciprocal Array): "
                );

                for(double v : gathered) {

                    System.out.print(v + " ");
                }

                System.out.println();
            }
        }

        // =====================================================
        // FINALIZE MPI ENVIRONMENT
        // =====================================================

        /*
         * Must be called after completing all MPI operations.
         */
        MPI.Finalize();
    }
}