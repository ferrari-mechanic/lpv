# CORBA COMPLETE NOTES
## Simple + Crisp Viva Preparation Notes

---

# MOST ASKED VIVA QUESTIONS

---

## 1. What is CORBA?

CORBA stands for:

```text
Common Object Request Broker Architecture
```

It is a middleware technology used for communication between distributed objects.

---

## 2. Why is CORBA used?

CORBA is used to allow applications running on different machines and written in different languages to communicate with each other.

---

## 3. What problem does CORBA solve?

Without CORBA:

- Different systems cannot communicate easily
- Different programming languages are incompatible
- Remote object communication becomes difficult

CORBA solves these problems using ORB.

---

## 4. What is ORB?

ORB = Object Request Broker.

It acts as a middleman between client and server objects.

---

## 5. What is IDL?

IDL = Interface Definition Language.

It defines methods that can be remotely accessed by clients.

---

## 6. Why do we need IDL?

Because client and server may use different programming languages.

IDL provides a common interface understood by all languages.

---

## 7. What is object brokering?

Object brokering means enabling communication between distributed objects through middleware.

---

## 8. What is a distributed application?

An application where client and server run on different machines and communicate over network.

---

## 9. What is Naming Service in CORBA?

Naming Service stores object names and helps clients locate remote objects.

---

## 10. What is a servant in CORBA?

Servant = actual implementation object on server side.

Example:

```java
class StringImpl extends StringOperationsPOA
```

---

## 11. What is Stub in CORBA?

Stub acts as a local representative of remote object on client side.

Client calls stub as if object is local.

---

## 12. What is Skeleton in CORBA?

Skeleton receives client request on server side and forwards it to actual object.

---

## 13. What is POA?

POA = Portable Object Adapter.

Responsible for managing CORBA objects.

---

## 14. Difference between RMI and CORBA?

| RMI | CORBA |
|---|---|
| Java only | Multiple languages |
| Easier | More complex |
| Platform dependent | Platform independent |
| Modern Java use | Enterprise distributed systems |

---

## 15. Advantages of CORBA?

- Language independent
- Platform independent
- Distributed computing
- Reusable services

---

## 16. Disadvantages of CORBA?

- Complex
- Difficult debugging
- Heavy architecture
- Old technology

---

## 17. Applications of CORBA?

- Banking
- Telecom
- Enterprise systems
- Distributed computing

---

# WHAT IS CORBA?

CORBA is a standard developed by OMG (Object Management Group).

It allows communication between distributed objects regardless of:

- Programming language
- Operating system
- Hardware platform

---

# SIMPLE REAL LIFE EXAMPLE

Suppose:

- Client application is written in Java
- Server application is written in C++
- Both are on different machines

Normally communication is difficult.

CORBA allows both to communicate using ORB.

---

# WHY WAS CORBA CREATED?

Before CORBA:

- Systems were tightly coupled
- Different languages were incompatible
- Remote communication was difficult

CORBA solved this by introducing standard distributed object communication.

---

# WHAT IS DISTRIBUTED COMPUTING?

Distributed computing means:

```text
Processing happens across multiple machines connected by network.
```

Example:

- Client requests operation
- Server performs operation
- Result returned to client

---

# HOW CORBA WORKS

---

# STEP BY STEP FLOW

```text
Client
   ↓
Stub
   ↓
ORB
   ↓
Network
   ↓
ORB
   ↓
Skeleton
   ↓
Servant Object
```

---

# SIMPLE FLOW EXPLANATION

---

## Step 1 : Client calls method

Example:

```java
obj.reverseString("hello")
```

---

## Step 2 : Stub receives request

Stub acts like local object.

---

## Step 3 : ORB transfers request

ORB sends request over network.

---

## Step 4 : Skeleton receives request

Skeleton forwards request to servant object.

---

## Step 5 : Servant executes logic

Example:

```java
return new StringBuilder(str).reverse().toString();
```

---

## Step 6 : Result returned back

Client receives result.

---

# COMPONENTS OF CORBA

---

# 1. ORB

Object Request Broker.

Acts as communication middleware.

Main job:

- Transfer requests
- Locate remote objects
- Handle communication

---

# 2. IDL

Interface Definition Language.

Defines remote methods.

Example:

```idl
interface StringOperations {

    string reverseString(in string str);
};
```

---

# 3. Stub

Client-side proxy object.

Looks like local object to client.

---

# 4. Skeleton

Server-side request receiver.

Passes request to servant.

---

# 5. Servant

Actual implementation object.

Contains business logic.

---

# 6. Naming Service

Helps clients find server objects using names.

Example:

```text
StringService
```

---

# 7. POA

Portable Object Adapter.

Responsible for:

- Object activation
- Request handling
- Object lifecycle management

---

# WHAT IS IDL?

IDL = Interface Definition Language.

Used to define remote methods.

---

# WHY IDL IS IMPORTANT

Suppose:

- Client = Java
- Server = C++

How will both understand method definitions?

IDL solves this problem.

---

# IDL EXAMPLE

```idl
module StringModule {

    interface StringOperations {

        string upperString(in string str);
    };
}
```

---

# WHAT DOES IDL COMPILER DO?

Command:

```bash
idlj -fall StringApp.idl
```

Generates:

- Stub
- Skeleton
- Helper classes
- Holder classes

Automatically.

---

# WHAT IS ORB?

ORB = Object Request Broker.

It is the heart of CORBA.

---

# RESPONSIBILITIES OF ORB

- Locate remote objects
- Send requests
- Receive responses
- Handle communication

---

# WHAT IS OBJECT BROKERING?

Object brokering means:

```text
Connecting distributed objects through middleware.
```

ORB performs brokering.

---

# WHAT IS A REMOTE OBJECT?

An object located on another machine but accessible like local object.

Example:

```java
obj.upperString("hello")
```

Client feels object is local.

But execution happens remotely.

---

# WHAT IS NAMING SERVICE?

Naming Service stores object references.

Client searches object by name.

Example:

```java
resolve_str("StringService")
```

---

# WHAT IS POA?

POA = Portable Object Adapter.

Acts between ORB and servant object.

---

# FUNCTIONS OF POA

- Activates objects
- Manages requests
- Handles object references

---

# FEATURES OF CORBA

---

## 1. Platform Independent

Works on Windows, Linux, Mac.

---

## 2. Language Independent

Supports:

- Java
- C++
- Python
- COBOL

---

## 3. Distributed Processing

Processing can happen on remote machine.

---

## 4. Object Oriented

Everything is object based.

---

## 5. Scalability

Can handle large enterprise systems.

---

# ADVANTAGES OF CORBA

---

## 1. Reusability

Remote services can be reused.

---

## 2. Interoperability

Different languages communicate.

---

## 3. Flexibility

Works across platforms.

---

## 4. Distributed Architecture

Supports remote processing.

---

# DISADVANTAGES OF CORBA

---

## 1. Complex Architecture

Too many components.

---

## 2. Difficult Debugging

Distributed debugging is hard.

---

## 3. Heavyweight

Requires many generated files.

---

## 4. Performance Overhead

Slower than local execution.

---

# WHEN TO USE CORBA?

Use CORBA when:

- Multiple systems communicate
- Different languages are involved
- Distributed computing required

---

# WHEN NOT TO USE CORBA?

Avoid CORBA when:

- Simple applications
- Small projects
- High performance needed
- Modern lightweight APIs preferred

---

# CORBA VS RMI

| Feature | CORBA | RMI |
|---|---|---|
| Language Support | Multi-language | Java only |
| Complexity | High | Low |
| Platform Support | Multi-platform | Mainly Java |
| Performance | Moderate | Faster in Java |
| Usage | Enterprise | Java apps |

---

# CORBA VS WEB SERVICES

| CORBA | Web Services |
|---|---|
| Object based | Message based |
| Binary communication | XML/JSON |
| Complex | Easier |
| Faster internally | Better internet support |

---

# COMMON COMMANDS

---

# Generate CORBA Files

```bash
idlj -fall StringApp.idl
```

---

# Compile

```bash
javac *.java StringModule/*.java
```

---

# Start Naming Service

```bash
orbd -ORBInitialPort 1050
```

---

# Run Server

```bash
java Server -ORBInitialPort 1050 -ORBInitialHost localhost
```

---

# Run Client

```bash
java Client -ORBInitialPort 1050 -ORBInitialHost localhost
```

---

# IMPORTANT TERMS

| Term | Meaning |
|---|---|
| ORB | Communication middleware |
| IDL | Interface definition language |
| Stub | Client proxy |
| Skeleton | Server request receiver |
| Servant | Actual implementation |
| Naming Service | Object locator |
| POA | Object manager |

---

# VERY SHORT EXAM DEFINITIONS

---

## CORBA

Middleware for distributed object communication.

---

## ORB

Handles communication between client and server.

---

## IDL

Defines remote interfaces.

---

## Stub

Client-side representative of remote object.

---

## Skeleton

Server-side request handler.

---

## Distributed Application

Application running on multiple machines.

---

# MEMORY TRICK

```text
Client → Stub → ORB → Skeleton → Servant
```

Remember this full flow.

---

# FINAL SUMMARY

CORBA is a middleware architecture used for distributed object communication.

Main ideas:

- ORB handles communication
- IDL defines interfaces
- Stub and Skeleton handle remote calls
- Naming Service locates objects
- POA manages server objects

Used mainly in enterprise distributed systems.

---