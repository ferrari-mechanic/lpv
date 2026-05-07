# Java Web Service - Run Guide

---

# Files Required

## Server File

```text
WebService.java
```

## Client File

```text
Client.java
```

---

# Compile Both Files

```bash
javac WebService.java
javac Client.java
```

---

# 1. RUN ON SAME MACHINE (LOCALHOST)

---

# Terminal 1 → Start Server

```bash
java WebService
```

Expected Output:

```text
Server running at http://localhost:8000
```

---

# Terminal 2 → Run Client

```bash
java Client
```

Expected Output:

```text
Response: Simple Interest = 10.0
```

---

# Different Service URLs

## Calculator

```java
String url = "http://localhost:8000/add?a=10&b=20";
```

---

## Simple Interest

```java
String url = "http://localhost:8000/interest?p=10&r=20&t=5";
```

---

## Hello User

```java
String url = "http://localhost:8000/hello?name=Om";
```

---

## Miles to KM

```java
String url = "http://localhost:8000/convert?miles=5";
```

---

# 2. RUN ON DIFFERENT PHYSICAL MACHINES

---

# Machine Setup

| Machine | Role |
|---|---|
| Machine 1 | Server |
| Machine 2 | Client |

---

# Step 1 → Find Server IP

On server machine:

## Windows

```bash
ipconfig
```

## Linux/Mac

```bash
ifconfig
```

Example IP:

```text
192.168.1.10
```

---

# Step 2 → Modify Client URL

Replace:

```java
http://localhost:8000
```

with:

```java
http://192.168.1.10:8000
```

Example:

```java
String url = "http://192.168.1.10:8000/interest?p=10&r=20&t=5";
```

---

# Step 3 → Start Server on Machine 1

```bash
java WebService
```

---

# Step 4 → Run Client on Machine 2

```bash
java Client
```

---

# Example URLs for Physical Machines

## Calculator

```java
String url = "http://192.168.1.10:8000/add?a=10&b=20";
```

---

## Interest

```java
String url = "http://192.168.1.10:8000/interest?p=10&r=20&t=5";
```

---

## Hello

```java
String url = "http://192.168.1.10:8000/hello?name=Om";
```

---

## Miles to KM

```java
String url = "http://192.168.1.10:8000/convert?miles=5";
```

---

# Network Requirements

Both machines must:

- be connected to same WiFi/LAN
- allow port 8000 in firewall
- ping each other successfully

---

# Test Connectivity

From client machine:

```bash
ping 192.168.1.10
```

---

# Firewall Note

Allow:

```text
Port 8000
Java Platform SE Binary
```

through firewall.

---

# Quick Summary

## Localhost

```text
localhost
```

Used when:

```text
Server and client are on same machine
```

---

## Physical Machines

```text
actual IP address
```

Used when:

```text
Server and client are on different machines
```

---