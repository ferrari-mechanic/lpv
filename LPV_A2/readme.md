# 📘 Assignment 2 – Distributed Computing using MPJ Express

## 👨‍💻 Title

Implementation of Distributed Computation using **MPJ Express (Java MPI)**

---

## 🎯 Objective

To design and implement a distributed application using **Message Passing Interface (MPI)** concepts in Java using **MPJ Express**, where:

* Data is distributed among multiple processes
* Each process performs computation
* Results are combined using parallel communication

---

## 🧠 Theory

### 🔹 What is MPI?

MPI (Message Passing Interface) is a standard for communication between processes in a distributed system. It allows multiple processes to communicate with each other by sending and receiving messages.

---

### 🔹 What is MPJ Express?

MPJ Express is a **Java implementation of MPI** that allows parallel programming using message passing across multiple processes.

---

### 🔹 Key Concepts Used

#### 1. **Process**

Each running instance of the program is called a process. Each process has a unique ID called **rank**.

#### 2. **Rank**

* `rank = 0` → Root process
* Other ranks → Worker processes

---

#### 3. **Communicator**

`MPI.COMM_WORLD`

* Default communicator that includes all processes

---

#### 4. **Scatter**

Distributes data from the root process to all processes.

```
Root → sends parts of array → all processes
```

---

#### 5. **Reduce**

Combines results from all processes into a single result (e.g., sum, multiplication).

---

#### 6. **Gather**

Collects results from all processes back to the root.

---

## ⚙️ Variants Implemented

| Operation      | Description                                |
| -------------- | ------------------------------------------ |
| Sum            | Adds elements distributed across processes |
| Multiplication | Multiplies elements                        |
| Average        | Computes mean using total sum              |
| Reciprocal     | Computes reciprocal of each element        |

---

## 🧑‍💻 Code Structure

* `MPJTemplate.java`

  * Contains all operations
  * Uses an `operation` flag to switch between variants

---

## 🔁 How It Works

1. Root process initializes an array
2. Data is distributed using **Scatter**
3. Each process performs computation
4. Results are combined using:

   * `Reduce` (for sum, multiplication, average)
   * `Gather` (for reciprocal)
5. Final result is printed by root process

---

## ⚙️ System Requirements

* Linux / Ubuntu
* Java JDK installed
* MPJ Express installed

---

## 🛠️ Setup Instructions

### 1. Set Environment Variables

```bash
export MPJ_HOME=$HOME/mpj-v0_44
export PATH=$MPJ_HOME/bin:$PATH
```

---

### 2. Compile the Program

```bash
javac -cp .:$MPJ_HOME/lib/mpj.jar MPJTemplate.java
```

---

### 3. Run the Program

```bash
mpjrun.sh -np 4 -cp . MPJTemplate
```

* `-np 4` → number of processes

---

## 🔁 Changing Variants

Inside code:

```java
int operation = 1;
```

| Value | Operation      |
| ----- | -------------- |
| 1     | Sum            |
| 2     | Multiplication |
| 3     | Average        |
| 4     | Reciprocal     |

---

## 📌 Sample Output

```
Process 0 received: 1
Process 1 received: 2
Process 2 received: 3
Process 3 received: 4

Total Sum = 10
```

---

## 🎯 Advantages

* Parallel execution improves performance
* Efficient handling of large computations
* Demonstrates distributed system concepts

---

## ⚠️ Limitations

* Requires proper environment setup
* Debugging is harder than sequential programs
* Communication overhead exists

---

## 🎓 Viva Questions

### Q1. What is MPI?

MPI is a communication protocol used for parallel computing where processes exchange data through messages.

---

### Q2. What is Scatter?

Scatter distributes parts of data from root to all processes.

---

### Q3. What is Reduce?

Reduce combines results from all processes into one result.

---

### Q4. Difference between MPI and OpenMP?

| MPI                | OpenMP           |
| ------------------ | ---------------- |
| Distributed memory | Shared memory    |
| Multiple processes | Multiple threads |
| More complex       | Easier           |

---

### Q5. What is Rank?

Rank is the unique ID assigned to each process.

---

## ✅ Conclusion

The program successfully demonstrates distributed computation using MPJ Express by applying MPI concepts such as Scatter, Reduce, and Gather. It efficiently performs multiple operations using a single reusable template.

---