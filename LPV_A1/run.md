# Java RMI Programs (1.1 – 1.11)
## Multi-threaded Client/Server Communication using Java RMI

---

# AIM

Implement multi-threaded client/server process communication using Java RMI for:

1. Addition of Numbers
2. Multiplication of Numbers
3. Division of Numbers
4. Subtraction of Numbers
5. Power Calculation
6. Celsius to Fahrenheit Conversion
7. Miles to Kilometer Conversion
8. Echo Server
9. Compare 2 Strings
10. Count Vowels
11. Factorial of Number

All programs use the same structure.  
Only the operation logic changes.

---

# FILES REQUIRED

Keep these files in one folder:

- CalcInterface.java
- CalcImpl.java
- CalcServer.java
- CalcClient.java

---

# PROGRAM CHANGES

| Program | Logic Change |
|---|---|
| Addition | `a + b` |
| Multiplication | `a * b` |
| Division | `a / b` |
| Subtraction | `a - b` |
| Power | `Math.pow(a,b)` |
| Celsius → Fahrenheit | `(a * 9/5) + 32` |
| Miles → Kilometer | `a * 1.609` |
| Echo Server | `"Hello " + name` |
| Compare Strings | Return lexicographically larger string |
| Count Vowels | Count vowels in string |
| Factorial | Compute factorial using loop |

---

# MULTI-THREADING

Multiple clients are created using threads.

Example:

- 5 client threads send requests simultaneously
- Server handles multiple requests concurrently
- Each request is processed by separate RMI thread

This demonstrates:

- Concurrent execution
- Multi-threaded communication
- Distributed processing

---

# HOW TO RUN ON LOCALHOST

## STEP 1: Compile Files

Open terminal in project folder:

```bash
javac *.java
```

---

## STEP 2: Open Two Terminals

---

## TERMINAL 1 → START SERVER

```bash
java CalcServer
```

Expected Output:

```text
Server Ready...
```

Keep this terminal running.

---

## TERMINAL 2 → RUN CLIENT

```bash
java CalcClient
```

Expected Output:

```text
Thread-0 → Result: ...
Thread-1 → Result: ...
Thread-2 → Result: ...
Thread-3 → Result: ...
Thread-4 → Result: ...
```

---

# SERVER SIDE OUTPUT

```text
Handled by: RMI TCP Connection(...)
```

This confirms:

- Multiple requests are handled simultaneously
- Multi-threading is working correctly

---

# RUNNING ON TWO DIFFERENT MACHINES

Assume:

| Machine | Role | Example IP |
|---|---|---|
| Machine A | Server | 192.168.1.10 |
| Machine B | Client | 192.168.1.20 |

Both machines must be connected to the same network.

---

# STEP 1: FIND SERVER IP ADDRESS

## Linux/macOS

```bash
ifconfig
```

OR

```bash
ip addr
```

---

## Windows

```bash
ipconfig
```

Example IP:

```text
192.168.1.10
```

---

# STEP 2: MODIFY CLIENT CONNECTION

Replace:

```text
localhost
```

with:

```text
Server IP Address
```

Example:

```text
192.168.1.10
```

This allows client machine to connect to remote server.

---

# STEP 3: COMPILE ON SERVER MACHINE

```bash
javac *.java
```

---

# STEP 4: START SERVER

```bash
java CalcServer
```

Expected Output:

```text
Server Ready...
```

Keep terminal open.

---

# COPYING FILES TO CLIENT MACHINE

Required files:

- CalcInterface.java
- CalcClient.java

OR copy entire project folder.

---

# METHOD 1: USING SCP (Recommended)

From client machine:

```bash
scp user@SERVER_IP:/path/to/project/*.java .
```

Example:

```bash
scp user@192.168.1.10:/home/project/*.java .
```

Explanation:

| Part | Meaning |
|---|---|
| scp | Secure Copy |
| user | Username on server |
| SERVER_IP | Server machine IP |
| /path/to/project | Project folder |
| . | Current folder |

Password may be requested.

---

# METHOD 2: USING SSH

Connect to remote machine:

```bash
ssh user@SERVER_IP
```

Example:

```bash
ssh user@192.168.1.10
```

This allows remote access to server machine.

---

# STEP 5: COMPILE CLIENT ON CLIENT MACHINE

```bash
javac *.java
```

---

# STEP 6: RUN CLIENT

```bash
java CalcClient
```

Expected Output:

```text
Thread-0 → Result: ...
Thread-1 → Result: ...
Thread-2 → Result: ...
```

---

# FIREWALL / PORT

Java RMI uses:

```text
Port 1099
```

Allow this port if connection fails.

---

# COMMON ERRORS

## Connection Refused

### Cause

Server not running

### Fix

```bash
java CalcServer
```

---

## Unknown Host

### Cause

Incorrect IP address

### Fix

Check server IP again.

---

## Port Already in Use

### Cause

RMI registry already running

### Fix

Terminate old process or restart machine.

---

# FINAL RESULT

Successfully implemented:

- Java RMI
- Multi-threaded client/server communication
- Remote Method Invocation
- Execution on localhost
- Execution on different machines
- SCP and SSH file transfer
- Arithmetic operations
- String operations
- Distributed processing

---