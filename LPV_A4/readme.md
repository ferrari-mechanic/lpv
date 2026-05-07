````md
# Berkeley Clock Synchronization Algorithm

## 1. Introduction

The Berkeley Algorithm is a clock synchronization algorithm used in distributed systems.

It was developed at the University of California, Berkeley. The main purpose of this algorithm is to synchronize the clocks of multiple computers connected in a network.

Unlike Network Time Protocol (NTP), the Berkeley algorithm does not use an external UTC time source. Instead, it calculates an average time from all participating systems and synchronizes every machine to that average.

The machine acting as the coordinator is called the:

- Time Daemon
- Master Server

Other systems are called:

- Clients
- Slave Machines

---

# 2. Theory of Berkeley Algorithm

## Need for Clock Synchronization

In distributed systems, each machine has its own clock.

Due to:
- clock drift
- hardware differences
- processing delays

all machines may show slightly different times.

This causes problems in:
- distributed databases
- transaction ordering
- distributed file systems
- event logging
- distributed computing

Therefore synchronization is required.

---

# Working Principle

The Berkeley algorithm works in the following steps:

1. The Time Daemon polls all client machines.
2. Each client sends its current local time.
3. The daemon calculates:
   - average time
   - clock differences
4. The daemon sends adjustment values to each client.
5. Every client adjusts its clock accordingly.

---

# Berkeley Synchronization Formula

Average Time:

\[
Average = \frac{T_s + T_1 + T_2 + ... + T_n}{n+1}
\]

Where:
- \(T_s\) = server time
- \(T_1, T_2 ... T_n\) = client times

---

Adjustment Formula:

\[
Adjustment = Average - ClientTime
\]

If adjustment is:
- positive → increase clock
- negative → decrease clock

---

# Features of Berkeley Algorithm

- Internal synchronization
- No UTC dependency
- Centralized approach
- Suitable for LAN environments
- Uses averaging method

---

# Time Daemon

The Time Daemon is the master server.

Responsibilities:
- request client times
- calculate average time
- send adjustments
- synchronize all systems

---

# Clock Drift

Clock drift means clocks run at slightly different speeds over time.

Example:
- Machine A gains 2 seconds/hour
- Machine B loses 1 second/hour

Berkeley algorithm periodically corrects this drift.

---

# Fault Tolerance

Faulty clocks can be ignored if they show very abnormal times.

Advanced implementations:
- remove outliers
- ignore delayed responses
- estimate network latency

---

# 3. Advantages

## Advantages of Berkeley Algorithm

### 1. No External UTC Needed
Works without internet access.

### 2. Good for Local Networks
Efficient in LAN-based distributed systems.

### 3. Simple Implementation
Easy to implement using sockets.

### 4. Average-Based Synchronization
Reduces impact of small clock differences.

### 5. Low Cost
No dedicated time hardware required.

---

# Disadvantages

## Disadvantages of Berkeley Algorithm

### 1. Centralized System
Failure of time daemon affects synchronization.

### 2. Network Delay Problems
Transmission delays can affect accuracy.

### 3. Not Suitable for Large Internet Systems
Better for smaller networks.

### 4. No Universal Time Reference
Only internally synchronized.

### 5. Less Accurate Than NTP
NTP provides better precision.

---

# Applications

## Applications of Berkeley Algorithm

- Distributed systems
- Distributed databases
- LAN synchronization
- Parallel computing
- Cluster computing
- File servers
- Educational simulations
- Research systems

---

# Comparison: Berkeley vs NTP

| Berkeley Algorithm | NTP |
|---|---|
| Internal average time | Uses UTC |
| LAN focused | Internet scale |
| Central daemon | Hierarchical servers |
| Less accurate | Highly accurate |
| Simple | Complex |

---

# 5. How to Run on Linux

# Step 3: Run Server

```bash
python3 server.py
```

---

# Step 4: Run Client

Open another terminal:

```bash
python3 client.py
```

---

# Running on Same Machine

Use:

```python
SERVER_IP = '127.0.0.1'
```

This uses localhost.

---

# 6. Running on Different Machines

## Step 1: Find Server IP Address

### Linux

```bash
ip addr
```

or

```bash
hostname -I
```

Example output:

```text
192.168.1.5
```

---

# Step 2: Update Client IP

In client.py:

```python
SERVER_IP = '192.168.1.5'
```

Replace with actual server IP.

---

# Step 3: Transfer Files from Machine A to Machine B

## Using SCP

From Machine A:

```bash
scp client.py username@192.168.1.10:/home/username/
```

Example:

```bash
scp client.py ubuntu@192.168.1.10:/home/ubuntu/
```

---

# Alternative: Using USB or Shared Folder

You can also:
- copy via USB drive
- use shared folders
- use GitHub
- use cloud storage

---

# Step 4: Run Programs

## On Server Machine

```bash
python3 server.py
```

## On Client Machine

```bash
python3 client.py
```

---

# Sample Output

## Server Output

```text
Server waiting for connection...
Connected to: ('192.168.1.11', 52344)

Server Time : 1715061000.0
Client Time : 1715060990.0
Average Time : 1715060995.0
Adjustment Sent : 5.0
```

---

## Client Output

```text
Old Client Time : 1715060990.0
Adjustment Received : 5.0
New Client Time : 1715060995.0
```

---

# Viva Questions

## Q1. What is Berkeley Algorithm?

A clock synchronization algorithm that synchronizes distributed system clocks using average time.

---

## Q2. Does Berkeley use UTC?

No. It uses internally calculated average time.

---

## Q3. What is Time Daemon?

The master server responsible for synchronization.

---

## Q4. What is clock drift?

Difference in clock speeds over time.

---

## Q5. Why use logical clocks in implementation?

Changing actual system time requires administrator privileges.

---

# Conclusion

The Berkeley Clock Synchronization Algorithm is a simple and efficient method for synchronizing clocks in distributed systems connected through a local network. It is easy to implement and widely used for educational demonstrations of distributed synchronization concepts.
````
