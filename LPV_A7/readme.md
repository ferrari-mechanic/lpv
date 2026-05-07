# 📘 Assignment 7 – Web Services (Java)

## 👨‍💻 Title

Implementation of **Web Services and Client Consumption** using Java

---

## 🎯 Objective

To create and consume web services that perform different operations such as:

* Calculator operations
* Simple Interest calculation
* Greeting user
* Unit conversion (Miles to Kilometer)

---

## 🧠 Theory

### 🔹 What is a Web Service?

A web service is a software system that allows communication between applications over a network using **HTTP protocol**.

---

### 🔹 Types of Web Services

| Type | Description                       |
| ---- | --------------------------------- |
| SOAP | Uses XML, complex                 |
| REST | Uses HTTP, simple and lightweight |

---

### 🔹 Approach Used

This implementation uses a **REST-like approach** with Java’s built-in HTTP server.

---

## 🔄 Working Principle

1. Server hosts multiple endpoints (URLs)
2. Client sends HTTP request
3. Server processes request
4. Server sends response back
5. Client displays output

---

## 🧑‍💻 Program Structure

### 🔹 Server (WebService.java)

* Hosts endpoints:

  * `/add`
  * `/interest`
  * `/hello`
  * `/convert`

### 🔹 Client (Client.java)

* Sends HTTP request
* Reads and prints response

---

## ⚙️ How to Run

### 1. Compile Server

```bash id="c1"
javac WebService.java
```

### 2. Run Server

```bash id="c2"
java WebService
```

Server runs at:

```
http://localhost:8000
```

---

### 3. Compile Client

```bash id="c3"
javac Client.java
```

### 4. Run Client

```bash id="c4"
java Client
```

---

## 🔁 Endpoints (Variants)

| Variant         | URL                        |
| --------------- | -------------------------- |
| Addition        | `/add?a=10&b=20`           |
| Simple Interest | `/interest?p=1000&r=5&t=2` |
| Hello User      | `/hello?name=Raj`          |
| Miles to KM     | `/convert?miles=10`        |

---

## 📌 Sample Output

```text id="c5"
Response: Sum = 30
```

---

## 🎯 Important Concepts

| Concept  | Description                     |
| -------- | ------------------------------- |
| Endpoint | URL where service is available  |
| HTTP     | Protocol used for communication |
| Client   | Requests service                |
| Server   | Provides service                |

---

## ⚖️ Advantages

* Simple and fast communication
* Platform independent
* Easy to implement

---

## ⚠️ Limitations

* Basic implementation (no security)
* Limited error handling

---

## 🎓 Viva Questions

### ❓ What is a Web Service?

A service that enables communication between applications over HTTP.

---

### ❓ What protocol is used?

HTTP

---

### ❓ Difference between SOAP and REST?

| SOAP      | REST      |
| --------- | --------- |
| XML-based | Uses HTTP |
| Complex   | Simple    |

---

### ❓ What is an endpoint?

A URL where the service is accessed.

---

### ❓ What is client-server model?

Client requests → Server responds

---

## 🎤 Viva One-Liner

> “A web service exposes functionality over HTTP that can be accessed by client applications.”

---

## 📌 Conclusion

The program successfully demonstrates web service creation and consumption using Java. Multiple operations are handled using different endpoints, showcasing the flexibility of web services.
