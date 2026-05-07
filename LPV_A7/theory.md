# Java Web Services - Complete Theory + Viva Notes

---

# 1. What is a Web Service?

A Web Service is:

> A software component that provides services over a network using HTTP.

It allows:

- client-server communication
- machine-to-machine interaction
- remote method execution

---

# 2. Main Idea

Client sends request:

```text
HTTP Request
```

Server processes request and returns:

```text
HTTP Response
```

---

# 3. In This Program

## Server

```text
WebService.java
```

Provides services.

---

## Client

```text
Client.java
```

Consumes services.

---

# 4. Services Implemented

| Service | URL |
|---|---|
| Calculator | /add |
| Simple Interest | /interest |
| Hello User | /hello |
| Miles to KM | /convert |

---

# 5. What is Service Consumption?

Consumption means:

> Using/accessing a web service from client application.

Example:

```java
URL u = new URL(url);
```

Client connects to server service.

---

# 6. Communication Flow

```text
Client Request
       ↓
Web Server
       ↓
Process Request
       ↓
Send Response
       ↓
Client Receives Result
```

---

# 7. Why Web Services are Needed?

## A. Platform Independence

Java client can communicate with:

- Python server
- .NET server
- PHP server

---

## B. Remote Access

Services accessible over network.

---

## C. Reusability

Single service usable by multiple clients.

---

## D. Scalability

Many clients can use same service.

---

# 8. Why HTTP is Used?

HTTP is:

- simple
- universal
- supported everywhere

Used for:

- browsers
- APIs
- web communication

---

# 9. Why Port 8000?

Server needs communication endpoint.

```java
new InetSocketAddress(8000)
```

8000 is chosen as custom HTTP port.

---

# 10. What is localhost?

```text
localhost = same machine
```

Equivalent to:

```text
127.0.0.1
```

---

# 11. Physical Machines

Instead of localhost:

```text
192.168.x.x
```

used for network communication.

---

# 12. What is HttpServer?

```java
HttpServer
```

Java built-in lightweight web server.

Used to:

- receive HTTP requests
- process requests
- send responses

---

# 13. What is createContext()?

Creates URL endpoint.

Example:

```java
server.createContext("/add", ...)
```

Means:

```text
/add URL service created
```

---

# 14. URL Parameters

Example:

```text
/add?a=10&b=20
```

Parameters:

| Parameter | Value |
|---|---|
| a | 10 |
| b | 20 |

---

# 15. Query String

```java
exchange.getRequestURI().getQuery()
```

Extracts:

```text
a=10&b=20
```

from URL.

---

# 16. Why split() is Used?

To separate parameters.

Example:

```java
query.split("&")
```

Converts:

```text
a=10&b=20
```

into:

```text
a=10
b=20
```

---

# 17. What is Response?

Output sent back to client.

Example:

```text
Sum = 30
```

---

# 18. HTTP Request Types

Most common:

| Type | Purpose |
|---|---|
| GET | Retrieve data |
| POST | Send data |
| PUT | Update data |
| DELETE | Delete data |

This program uses:

```text
GET
```

---

# 19. Why GET Method?

Because:

- simple
- parameters visible in URL
- suitable for small data

---

# 20. What Happens Internally?

# Step 1

Client creates URL.

---

# Step 2

HTTP request sent.

---

# Step 3

Server receives request.

---

# Step 4

Matching context executes.

---

# Step 5

Response generated.

---

# Step 6

Client reads response.

---

# 21. Calculator Service

URL:

```text
/add?a=10&b=20
```

Operation:

```text
10 + 20 = 30
```

---

# 22. Simple Interest Service

Formula:

:contentReference[oaicite:0]{index=0}

---

# 23. Hello User Service

Input:

```text
name=Om
```

Output:

```text
Hello Om
```

---

# 24. Miles to Kilometer Conversion

Formula:

:contentReference[oaicite:1]{index=1}

---

# 25. Why Common sendResponse() Method?

Avoids duplicate code.

Improves:

- readability
- maintainability
- reusability

---

# 26. Advantages

# A. Simple Architecture

Easy to understand.

---

# B. Platform Independent

Works across technologies.

---

# C. Lightweight

Uses built-in Java HTTP server.

---

# D. Reusable Services

Single server serves many clients.

---

# E. Network Accessible

Can run on different machines.

---

# 27. Disadvantages

# A. No Security

No authentication or encryption.

---

# B. No Error Handling

Invalid input may crash service.

---

# C. No Database Support

Only static processing.

---

# D. Basic HTTP Handling

Not suitable for enterprise-scale apps.

---

# 28. Applications

## 1. Banking Systems

Remote account operations.

---

## 2. Weather APIs

Provide weather data.

---

## 3. Online Shopping

Product and payment services.

---

## 4. Mobile Apps

Backend communication.

---

## 5. Cloud Services

Distributed service access.

---

# 29. Other Technologies for Web Services

| Technology | Language |
|---|---|
| Spring Boot | Java |
| Flask | Python |
| Django | Python |
| Node.js | JavaScript |
| ASP.NET | C# |
| PHP APIs | PHP |

---

# 30. Why Java is Good for Web Services?

# A. Platform Independent

```text
Write Once Run Anywhere
```

---

# B. Strong Networking Support

Built-in networking libraries.

---

# C. Multithreading

Handles multiple clients efficiently.

---

# D. Secure

Strong memory management.

---

# E. Enterprise Support

Widely used in industry.

---

# 31. Why Spring Boot is Preferred in Industry?

Because it provides:

- REST APIs
- dependency injection
- security
- database integration
- microservices support

This program uses only:

```text
core Java HTTP server
```

for simplicity.

---

# 32. REST API Concept

This program behaves like basic REST service.

REST uses:

- HTTP
- URLs
- stateless communication

---

# 33. Stateless Communication

Each request is independent.

Server does not remember previous request.

---

# 34. Difference Between Client and Server

| Client | Server |
|---|---|
| Requests service | Provides service |
| Consumes API | Hosts API |
| Receives response | Sends response |

---

# 35. Localhost vs Physical Machines

| Localhost | Physical Machine |
|---|---|
| Same system | Different systems |
| 127.0.0.1 | 192.168.x.x |
| Testing | Real networking |

---

# 36. Important Viva Questions

# Q1. What is a Web Service?

Software service accessible over network using HTTP.

---

# Q2. What is service consumption?

Using a web service from client application.

---

# Q3. Which protocol is used?

HTTP.

---

# Q4. Why port number is needed?

To identify communication endpoint.

---

# Q5. Difference between localhost and IP address?

localhost = same machine  
IP = different machine

---

# Q6. What is GET request?

HTTP request used to retrieve data.

---

# Q7. What is query string?

Parameters passed in URL.

---

# Q8. What is createContext()?

Creates URL endpoint/service.

---

# Q9. What is HttpServer?

Built-in Java HTTP server class.

---

# Q10. Why use web services?

For remote communication and interoperability.

---

# 37. Surprise Viva Questions

# Q1. Can browser access this service?

Yes.

Example:

```text
http://localhost:8000/add?a=10&b=20
```

---

# Q2. What if two clients access simultaneously?

Java server handles requests sequentially/basic concurrency.

---

# Q3. Is this SOAP or REST?

Closer to REST style.

---

# Q4. What if invalid input is given?

Program may throw exception.

---

# Q5. Why use HTTP instead of sockets directly?

HTTP is standardized and browser-friendly.

---

# Q6. Can mobile apps consume this service?

Yes.

Any HTTP client can consume it.

---

# Q7. Why not use database here?

Program is basic demonstration only.

---

# Q8. Can this run on cloud?

Yes.

Server can run on any machine with Java.

---

# Q9. Difference between API and Web Service?

All web services are APIs, but not all APIs are web services.

---

# Q10. What is REST?

Architectural style using HTTP and URLs.

---

# 38. Improvements Possible

## 1. Add POST Requests

Handle secure data sending.

---

## 2. Add JSON Responses

Industry-standard API format.

---

## 3. Add Database

Store persistent data.

---

## 4. Add Error Handling

Prevent crashes.

---

## 5. Add Authentication

Secure access.

---

# 39. Key Terms

| Term | Meaning |
|---|---|
| Web Service | Network-accessible software service |
| Client | Consumes service |
| Server | Provides service |
| HTTP | Communication protocol |
| Endpoint | URL service |
| REST | HTTP-based architecture |
| Query String | URL parameters |

---

# 40. Final Summary

This Java program demonstrates:

- web service creation
- HTTP communication
- client-server architecture
- service consumption

using:

- Java HttpServer
- URL handling
- query parameters
- HTTP GET requests

Services implemented:

✔ Calculator  
✔ Simple Interest  
✔ Hello User  
✔ Miles to KM Conversion  

The project explains core concepts of:

- distributed communication
- REST-like services
- networking
- remote procedure access

using simple Java-based web services.

---