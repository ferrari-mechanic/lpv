# Token Ring Algorithm in Distributed Systems

# Complete Theory Notes

---

# 1. Introduction

The **Token Ring Algorithm** is a distributed mutual exclusion algorithm used in distributed systems to ensure that **only one process enters the Critical Section (CS) at a time**.

It works by circulating a special message called a **TOKEN** among processes arranged logically in a ring.

Only the process holding the token is allowed to execute the critical section.

---

# 2. What is Mutual Exclusion?

## Definition

Mutual Exclusion means:

> Only one process can access a shared resource at a time.

---

## Example

Suppose multiple processes want to:

- write to same file
- update database
- use printer
- modify shared memory

If multiple processes access simultaneously:

- data corruption occurs
- race conditions happen
- inconsistent output is produced

So we need mutual exclusion.

---

# 3. What is Critical Section?

## Definition

Critical Section (CS) is:

> The part of program where shared resources are accessed.

---

## Example

```java
balance = balance + 100;
```

If two processes execute simultaneously:

- incorrect balance may occur

Hence CS must be protected.

---

# 4. What is Token Ring Algorithm?

## Definition

Token Ring is a distributed algorithm where:

- processes are connected logically in ring form
- one token continuously circulates
- only token holder enters CS

---

# 5. Why Token Ring Algorithm is Needed?

## Problems Solved

### 1. Prevents Race Condition

Only one process gets token.

---

### 2. Ensures Mutual Exclusion

Only token holder enters CS.

---

### 3. Avoids Deadlock

No process waits forever if token circulates properly.

---

### 4. Fairness

Every process gets chance in ring order.

---

# 6. Basic Components

## 1. Process

Independent execution unit.

Example:

```text
P1, P2, P3
```

---

## 2. Token

Special permission message.

Example:

```text
TOKEN
```

---

## 3. Critical Section

Protected code region.

---

## 4. Ring Topology

Processes connected logically in circular form.

Example:

```text
P1 → P2 → P3 → P1
```

---

# 7. Working Principle

## Step-by-Step Flow

### Step 1

One process initially has token.

---

### Step 2

Token is sent to next process.

---

### Step 3

Receiving process checks:

```text
Do I need CS?
```

---

### Step 4

If YES:

- enters CS
- executes task
- exits CS

---

### Step 5

Token forwarded to next process.

---

### Step 6

Cycle repeats forever.

---

# 8. Ring Structure

```text
        TOKEN
          ↓

+------+     +------+     +------+
| P1   | --> | P2   | --> | P3   |
+------+     +------+     +------+
    ^                           |
    |___________________________|
```

---

# 9. Real Meaning of Token

The token acts like:

```text
Permission Slip
```

Without token:

```text
NO ENTRY to Critical Section
```

---

# 10. Characteristics of Token Ring

| Feature | Description |
|---|---|
| Distributed | No central coordinator |
| Fair | All processes get chance |
| Ordered | Token moves sequentially |
| Safe | Prevents simultaneous CS access |
| Deterministic | Predictable behavior |

---

# 11. Advantages

# A. Simple to Understand

Very easy logic.

---

# B. No Starvation

Every process eventually receives token.

---

# C. Fair Scheduling

Processes execute in order.

---

# D. No Central Server

Fully distributed system.

---

# E. Efficient for Medium Networks

Good performance in controlled environments.

---

# 12. Disadvantages

# A. Token Loss Problem

If token disappears:

```text
System stops
```

---

# B. Process Failure

If one process crashes:

```text
Ring breaks
```

---

# C. Delay

Process must wait for token.

---

# D. Poor Scalability

Large rings increase waiting time.

---

# E. Single Token Dependency

Entire system depends on token.

---

# 13. Applications

## 1. Distributed Databases

Protects shared database access.

---

## 2. Printer Sharing

Only one machine prints at a time.

---

## 3. Network Communication

Used in token ring LAN systems.

---

## 4. File Systems

Controls file write access.

---

## 5. Resource Allocation

Manages shared hardware resources.

---

# 14. Real-Life Analogy

Imagine students sitting in circle.

A single pen is passed around.

Rule:

```text
Only student holding pen can speak.
```

Pen = TOKEN

Speaking = Critical Section

---

# 15. Conditions Satisfied

## Mutual Exclusion

✔ Only one process enters CS.

---

## Progress

✔ Token keeps moving.

---

## Bounded Waiting

✔ Every process gets chance.

---

# 16. Comparison with Other Algorithms

| Algorithm | Centralized | Token Based | Fairness |
|---|---|---|---|
| Central Server | Yes | No | Medium |
| Ricart-Agrawala | No | No | Good |
| Token Ring | No | Yes | Excellent |

---

# 17. Java Concepts Used

# A. Socket Programming

Processes communicate using sockets.

---

# B. ServerSocket

Used to receive token.

```java
ServerSocket server = new ServerSocket(myPort);
```

---

# C. Socket

Used to send token.

```java
Socket socket = new Socket("localhost", port);
```

---

# D. BufferedReader

Reads incoming messages.

---

# E. PrintWriter

Sends token message.

---

# F. Infinite Loop

Keeps token circulation alive.

```java
while(true)
```

---

# 18. Explanation of Code Flow

# Step 1: Program Starts

Arguments received:

```bash
java TokenRing 5000 5001 1
```

---

# Step 2: Create Server Socket

Each process listens on its own port.

```java
ServerSocket server = new ServerSocket(myPort);
```

---

# Step 3: Start Token

Starter process sends first token.

```java
if(start)
```

---

# Step 4: Receive Token

```java
Socket socket = server.accept();
```

Waits for token.

---

# Step 5: Read Message

```java
String msg = in.readLine();
```

---

# Step 6: Enter CS

If user enters:

```text
1
```

then process enters CS.

---

# Step 7: Simulate CS

```java
Thread.sleep(500);
```

---

# Step 8: Pass Token

```java
sendToken(nextPort);
```

---

# 19. Why Ports are Used?

Each process needs unique communication endpoint.

Example:

| Process | Port |
|---|---|
| P1 | 5000 |
| P2 | 5001 |
| P3 | 5002 |

---

# 20. Why Sockets are Used?

Sockets enable:

- machine-to-machine communication
- process communication
- distributed execution

---

# 21. Why Close Socket?

Important to avoid:

- memory leak
- port exhaustion
- connection overflow

---

# 22. Localhost vs Physical Machines

# Localhost

```java
localhost
```

Means:

```text
same computer
```

---

# Physical Machines

```java
192.168.x.x
```

Means:

```text
different computers on network
```

---

# 23. Token Ring in Real Networks

IBM originally developed Token Ring LAN.

Features:

- circular communication
- deterministic access
- collision-free communication

---

# 24. Failure Situations

# A. Token Lost

Solution:

- regenerate token

---

# B. Node Failure

Solution:

- bypass failed node

---

# C. Duplicate Tokens

Problem:

- multiple CS entries

Solution:

- token monitoring

---

# 25. Improvements Possible

## 1. Automatic Token Recovery

Regenerate lost token.

---

## 2. Dynamic Ring Formation

Processes join/leave dynamically.

---

## 3. Fault Tolerance

Handle machine crashes.

---

## 4. GUI Visualization

Display token movement graphically.

---

## 5. Multithreading

Improve performance.

---

# 26. Time Complexity

## Token Passing

```text
O(1)
```

per transfer.

---

## Worst Waiting Time

```text
O(n)
```

where:

```text
n = number of processes
```

---

# 27. Space Complexity

Very small.

Only token and socket buffers needed.

---

# 28. Important Interview Questions

## Q1. Why is Token Ring Fair?

Because token moves sequentially.

---

## Q2. Can Two Processes Enter CS Together?

No.

Only one token exists.

---

## Q3. What Happens if Token is Lost?

System stops until token regenerated.

---

## Q4. Why Use Ring Topology?

Provides ordered access.

---

## Q5. Is Token Ring Centralized?

No.

It is fully distributed.

---

# 29. Key Terms

| Term | Meaning |
|---|---|
| Token | Permission message |
| CS | Critical Section |
| Mutual Exclusion | Single process access |
| Socket | Communication endpoint |
| Port | Unique process identifier |
| Distributed System | Multiple connected machines |

---

# 30. Final Summary

The Token Ring Algorithm is a:

- distributed mutual exclusion algorithm
- token-based synchronization technique
- fair and ordered resource allocation method

It ensures:

✔ Mutual Exclusion  
✔ Fairness  
✔ No Race Conditions  
✔ Sequential Access  

But suffers from:

✘ Token Loss  
✘ Node Failure  
✘ Waiting Delays  

The Java implementation uses:

- sockets
- ports
- server-client communication
- token passing mechanism

to simulate distributed process coordination.

---