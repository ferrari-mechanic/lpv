# Token Ring Algorithm - Run Guide

## File Required

Save the code as:

```bash
TokenRing.java
```

Compile using:

```bash
javac TokenRing.java
```

---

# 1. RUN ON SAME MACHINE (LOCALHOST)

## Example Ring

We create 3 processes:

| Process | My Port | Next Port |
|----------|----------|------------|
| P1 | 5000 | 5001 |
| P2 | 5001 | 5002 |
| P3 | 5002 | 5000 |

P1 starts the token circulation.

---

## Open 3 Different Terminals

---

### TERMINAL 1

```bash
java TokenRing 5000 5001 1
```

- `5000` → current process port
- `5001` → next process port
- `1` → starts token

---

### TERMINAL 2

```bash
java TokenRing 5001 5002 0
```

---

### TERMINAL 3

```bash
java TokenRing 5002 5000 0
```

---

## Expected Flow

```text
Token sent to : 5001
Token received on port: 5001
Want to enter CS(1/0)?
```

If you enter:

```text
1
```

then:

```text
Entering CS
Exiting CS
```

Then token moves to next process.

---

# 2. RUN ON DIFFERENT PHYSICAL MACHINES

## Important Change Required

Current code uses:

```java
Socket socket = new Socket("localhost", port);
```

This works ONLY on same machine.

For different machines, replace it with:

```java
Socket socket = new Socket(ipAddress, port);
```

---

# Updated sendToken Function

Replace entire function with:

```java
static void sendToken(String ipAddress, int port) throws Exception {

    Socket socket = new Socket(ipAddress, port);

    PrintWriter out = new PrintWriter(
        socket.getOutputStream(),
        true
    );

    out.println("TOKEN");

    System.out.println(
        "Token sent to : " + ipAddress + ":" + port
    );

    socket.close();
}
```

---

# Also Update Main Method

## New Command Format

```bash
java TokenRing <myPort> <nextIP> <nextPort> <Start(0/1)>
```

Example:

```bash
java TokenRing 5000 192.168.1.20 5001 1
```

---

# Modify Argument Parsing

Replace:

```java
if(args.length < 3)
```

with:

```java
if(args.length < 4)
```

---

Replace:

```java
int myPort = Integer.parseInt(args[0]);
int nextPort = Integer.parseInt(args[1]);
boolean start = Integer.parseInt(args[2]) == 1;
```

with:

```java
int myPort = Integer.parseInt(args[0]);

String nextIP = args[1];

int nextPort = Integer.parseInt(args[2]);

boolean start = Integer.parseInt(args[3]) == 1;
```

---

# Replace sendToken Calls

Replace:

```java
sendToken(nextPort);
```

with:

```java
sendToken(nextIP, nextPort);
```

Do this for BOTH occurrences.

---

# Example Setup (3 Physical Machines)

## Machine 1

IP:

```text
192.168.1.10
```

Run:

```bash
java TokenRing 5000 192.168.1.11 5001 1
```

---

## Machine 2

IP:

```text
192.168.1.11
```

Run:

```bash
java TokenRing 5001 192.168.1.12 5002 0
```

---

## Machine 3

IP:

```text
192.168.1.12
```

Run:

```bash
java TokenRing 5002 192.168.1.10 5000 0
```

---

# Network Requirements

## All Machines Must:

- Be connected to same network/WiFi
- Be able to ping each other
- Allow firewall access to ports

---

# Test Connectivity

From one machine:

```bash
ping 192.168.1.11
```

---

# Firewall Note

If connection fails:

- Allow Java through firewall
- Open ports (5000, 5001, 5002)

---

# Full Execution Flow

```text
Machine 1 sends token
↓
Machine 2 receives token
↓
Machine 2 enters CS
↓
Machine 2 forwards token
↓
Machine 3 receives token
↓
Machine 3 forwards token
↓
Machine 1 receives token again
```

---

# Summary

## Localhost Version

Uses:

```java
localhost
```

Runs on:
- Same computer
- Multiple terminals

---

## Distributed Version

Uses:

```java
actual IP addresses
```

Runs on:
- Multiple physical machines
- Real distributed system

---