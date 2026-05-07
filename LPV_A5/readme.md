# Token Ring Simulation using Sockets (Java)

## 📌 Overview

This project demonstrates the **Token Ring Mutual Exclusion Algorithm**, a classic concept in Distributed Systems.

In this implementation:

* Each process runs as an **independent Java program**
* Processes communicate using **TCP sockets**
* A **token message** circulates in a ring
* Only the process holding the token can enter the **Critical Section (CS)**

👉 This version supports running on **different physical machines over a network**

---

## 🧠 Theory

### 🔁 What is Token Ring?

* Processes are arranged in a **logical ring**
* A **token** is passed sequentially
* Only the token holder executes the CS

---

### 🔒 Mutual Exclusion

* Only one token exists
* Only one process can enter CS at a time
* Token acts as a **logical lock**

---

### 📡 Why Multi-Machine Execution?

Running on different systems makes it a **true distributed system**:

* No shared memory
* Communication via network
* Real-world behavior (latency, failures)

---

## 🌐 Network Requirements

Before running on different machines, ensure:

* All machines are on the **same network (LAN/WiFi)**
* You know each machine’s **IP address**
* Required ports are **open and not blocked**

---

## 🔍 Find Your IP Address

### 🐧 Linux / Ubuntu

```bash
ip a
```

### 🪟 Windows

```bash
ipconfig
```

Look for something like:

```text
192.168.1.5
```

---

## ⚙️ Required Code Change

In your program, replace:

```java
new Socket("localhost", port);
```

with:

```java
new Socket(nextHost, port);
```

And update your program to accept `nextHost` as input:

```java
String nextHost = args[1];
int nextPort = Integer.parseInt(args[2]);
```

---

## ▶️ Updated Run Format

```bash
java TokenRing2Process <myPort> <nextHost> <nextPort> <startFlag>
```

---

## 🖥️ Example: 3 Machines Setup

Assume:

| Machine   | IP Address   |
| --------- | ------------ |
| Machine A | 192.168.1.10 |
| Machine B | 192.168.1.11 |
| Machine C | 192.168.1.12 |

---

### 🔁 Ring Configuration

```text
A → B → C → A
```

---

### 🖥️ Machine A

```bash
java TokenRing2Process 6000 192.168.1.11 6001 1
```

---

### 🖥️ Machine B

```bash
java TokenRing2Process 6001 192.168.1.12 6002 0
```

---

### 🖥️ Machine C

```bash
java TokenRing2Process 6002 192.168.1.10 6000 0
```

---

## ⚠️ Execution Order (VERY IMPORTANT)

Start processes in this order:

1. Machine B
2. Machine C
3. Machine A (starts token)

---

## 🔄 Token Flow

```text
192.168.1.10 → 192.168.1.11 → 192.168.1.12 → 192.168.1.10
```

---

## ❌ Common Issues & Fixes

### 🔴 Connection Refused

**Cause:** Target process not running
**Fix:** Start receiver first

---

### 🔴 Host Not Reachable

**Cause:** Wrong IP or network issue
**Fix:** Verify IP and network connectivity

---

### 🔴 Firewall Blocking

**Cause:** Port blocked
**Fix:** Allow port in firewall

#### Example (Linux):

```bash
sudo ufw allow 6000
sudo ufw allow 6001
sudo ufw allow 6002
```

---

### 🔴 Token Not Moving

**Cause:** Wrong ring configuration
**Fix:** Ensure proper circular chain

---

## 🧪 Testing Connectivity

Before running, test using:

```bash
ping <IP_ADDRESS>
```

Example:

```bash
ping 192.168.1.11
```

---

## 🧠 Viva Points (Important)

### Q1. Why use IP instead of localhost?

**Answer:**
Because processes are on different machines, communication must happen over network using IP addresses.

---

### Q2. What happens if a machine fails?

**Answer:**
Token is lost and system stops unless recovery mechanism is implemented.

---

### Q3. Is this a real distributed system?

**Answer:**
Yes, processes run on different machines and communicate via network sockets.

---

### Q4. What ensures mutual exclusion?

**Answer:**
The token ensures only one process enters the critical section.

---

## 🚀 Advantages of Multi-Machine Setup

* Realistic simulation
* Demonstrates actual network communication
* Shows distributed coordination

---

## ⚠️ Limitations

* No fault tolerance
* No token recovery
* Depends on network reliability

---

## ✅ Conclusion

This implementation demonstrates:

* Real distributed mutual exclusion
* Token passing using network sockets
* Multi-process coordination across machines

---

## 📌 Author Notes

For lab/demo:

* Use 2–3 machines (simpler to manage)
* Clearly explain token flow
* Emphasize: **“Token = Mutual Exclusion”**

---
