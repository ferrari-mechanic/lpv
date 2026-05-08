# CORBA Distributed Application
## String Reverse and Uppercase Conversion

---

# AIM

Develop a distributed application using CORBA to:

1. Reverse a String
2. Convert String to Uppercase

Demonstrate Object Brokering using CORBA.

---

# REQUIREMENTS

- Java JDK 8 preferred
- CORBA support
- Two terminals minimum
- Same network for 2-machine execution

---

# PROJECT STRUCTURE

```text
CORBA/
│
├── StringApp.idl
├── StringImpl.java
├── Server.java
├── Client.java
│
└── StringModule/   ← Generated automatically
```

---

# STEP 1 : CREATE IDL FILE

## File: `StringApp.idl`

```idl
module StringModule {

    interface StringOperations {

        string reverseString(in string str);

        string upperString(in string str);
    };
}
```

---

# STEP 2 : GENERATE CORBA FILES

Open terminal inside project folder.

Run:

```bash
idlj -fall StringApp.idl
```

This creates generated files inside:

```text
StringModule/
```

Example generated files:

```text
StringOperations.java
StringOperationsHelper.java
StringOperationsHolder.java
StringOperationsPOA.java
_ StringOperationsStub.java
```

---

# STEP 3 : CREATE IMPLEMENTATION FILE

## File: `StringImpl.java`

```java
import StringModule.*;
import org.omg.CORBA.*;

class StringImpl extends StringOperationsPOA {

    // Reverse String
    public String reverseString(String str) {

        return new StringBuilder(str).reverse().toString();
    }

    // Convert to Uppercase
    public String upperString(String str) {

        return str.toUpperCase();
    }
}

/*
========================================
EXPLANATION
========================================

extends StringOperationsPOA
-> Inherits CORBA generated abstract class.

reverseString()
-> Uses Java reverse() function.

upperString()
-> Uses Java toUpperCase() function.

This class contains actual logic executed on server.
*/
```

---

# STEP 4 : CREATE SERVER FILE

## File: `Server.java`

```java
import StringModule.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;

class Server {

    public static void main(String args[]) {

        try {

            // Initialize ORB
            ORB orb = ORB.init(args, null);

            // Get RootPOA
            POA rootpoa = POAHelper.narrow(
                    orb.resolve_initial_references("RootPOA"));

            // Activate POA
            rootpoa.the_POAManager().activate();

            // Create servant
            StringImpl obj = new StringImpl();

            // Convert servant to CORBA reference
            org.omg.CORBA.Object ref =
                    rootpoa.servant_to_reference(obj);

            StringOperations href =
                    StringOperationsHelper.narrow(ref);

            // Get naming context
            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            // Bind object
            String name = "StringService";

            NameComponent path[] = ncRef.to_name(name);

            ncRef.rebind(path, href);

            System.out.println("Server Started...");

            // Wait for requests
            orb.run();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}

/*
========================================
EXPLANATION
========================================

ORB
-> Object Request Broker.

RootPOA
-> Manages CORBA objects.

servant_to_reference()
-> Converts Java object into remote CORBA object.

Naming Service
-> Registers object using name.

orb.run()
-> Keeps server running.
*/
```

---

# STEP 5 : CREATE CLIENT FILE

## File: `Client.java`

```java
import StringModule.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

import java.util.Scanner;

class Client {

    public static void main(String args[]) {

        try {

            // Initialize ORB
            ORB orb = ORB.init(args, null);

            // Get naming service
            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            // Find remote object
            StringOperations obj =
                    StringOperationsHelper.narrow(
                            ncRef.resolve_str("StringService"));

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter String:");

            String str = sc.nextLine();

            // Remote method calls
            String rev = obj.reverseString(str);

            String upper = obj.upperString(str);

            System.out.println("Reversed String: " + rev);

            System.out.println("Uppercase String: " + upper);

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}

/*
========================================
EXPLANATION
========================================

resolve_str()
-> Finds remote server object.

obj.reverseString()
-> Calls remote reverse method.

obj.upperString()
-> Calls remote uppercase method.

Processing happens on server machine.
*/
```

---

# STEP 6 : COMPILE ALL FILES

Run:

```bash
javac *.java StringModule/*.java
```

---

# RUNNING ON LOCALHOST (SAME MACHINE)

---

# TERMINAL 1 : START ORBD

```bash
orbd -ORBInitialPort 1050
```

Keep terminal running.

---

# TERMINAL 2 : START SERVER

```bash
java Server -ORBInitialPort 1050 -ORBInitialHost localhost
```

Expected Output:

```text
Server Started...
```

---

# TERMINAL 3 : START CLIENT

```bash
java Client -ORBInitialPort 1050 -ORBInitialHost localhost
```

---

# SAMPLE OUTPUT

```text
Enter String:
hello

Reversed String: olleh
Uppercase String: HELLO
```

---

# RUNNING ON 2 DIFFERENT PHYSICAL MACHINES

---

# MACHINE 1 (SERVER MACHINE)

Assume server IP:

```text
192.168.1.10
```

---

## STEP 1 : START ORBD

```bash
orbd -ORBInitialPort 1050
```

---

## STEP 2 : START SERVER

```bash
java Server -ORBInitialPort 1050 -ORBInitialHost 192.168.1.10
```

---

# MACHINE 2 (CLIENT MACHINE)

Copy project files to client machine.

Compile if needed:

```bash
javac *.java StringModule/*.java
```

---

## RUN CLIENT

```bash
java Client -ORBInitialPort 1050 -ORBInitialHost 192.168.1.10
```

---

# IMPORTANT CONDITIONS

Both machines must:

- Be connected to same network
- Allow port 1050
- Have Java installed

---

# HOW TO FIND SERVER IP

---

# WINDOWS

```bash
ipconfig
```

Look for:

```text
IPv4 Address
```

---

# LINUX / UBUNTU

```bash
ifconfig
```

OR

```bash
ip addr
```

---

# VIVA QUESTIONS

---

## What is CORBA?

CORBA stands for:

```text
Common Object Request Broker Architecture
```

Used for distributed communication.

---

## What is ORB?

ORB = Object Request Broker.

Acts as middleware between client and server.

---

## What is IDL?

IDL = Interface Definition Language.

Defines remote methods.

---

## What is Object Brokering?

Communication between distributed objects using middleware.

---

## Advantages of CORBA

- Platform independent
- Language independent
- Distributed processing

---

## Disadvantages of CORBA

- Complex
- Slow compared to modern frameworks
- Difficult debugging

---

## Applications

- Banking systems
- Telecom systems
- Enterprise distributed applications

---