import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) throws Exception {

        // ===== URL CREATION =====

        // URL of the server
        // Query parameters:
        // p = principal
        // r = rate
        // t = time
        String url = "http://localhost:8000/interest?p=10&r=20&t=5";


        // ===== CREATE URL OBJECT =====

        // URL object stores the web address
        URL u = new URL(url);


        // ===== OPEN CONNECTION =====

        // openStream() connects to the server
        // InputStreamReader converts byte stream to character stream
        // BufferedReader reads data efficiently
        BufferedReader in = new BufferedReader(
            new InputStreamReader(u.openStream())
        );


        // ===== READ SERVER RESPONSE =====

        // Read one line sent by server
        String response = in.readLine();


        // ===== DISPLAY RESPONSE =====

        System.out.println("Response: " + response);


        // ===== CLOSE CONNECTION =====

        in.close();
    }
}


/*
========================================
EXPLANATION OF CLIENT PROGRAM
========================================

1. This program acts as a CLIENT
   in Client-Server communication.

2. The client sends a request
   to the server using a URL.

3. The server processes the request
   and sends back a response.

4. The client reads and displays
   the response.

========================================
URL USED
========================================

http://localhost:8000/interest?p=10&r=20&t=5

Breakdown:

localhost   → server running on same computer

8000        → port number

/interest   → server resource or API

?p=10&r=20&t=5

Query parameters:
p = Principal
r = Rate
t = Time

These values are sent to the server.

========================================
WORKING OF PROGRAM
========================================

Step 1:
Create URL object

URL u = new URL(url);

This stores the server address.

----------------------------------------

Step 2:
Open connection with server

u.openStream()

This creates a stream to communicate
with the server.

----------------------------------------

Step 3:
Read response from server

String response = in.readLine();

The server sends data back,
and the client reads it.

----------------------------------------

Step 4:
Display output

System.out.println(response);

The received server response
is printed on screen.

========================================
EXAMPLE
========================================

Suppose server calculates
Simple Interest:

SI = (P × R × T) / 100

Values sent:

P = 10
R = 20
T = 5

Calculation:

SI = (10 × 20 × 5) / 100
SI = 10

Server Response:

Response: 10

========================================
IMPORTANT CLASSES USED
========================================

1. URL
   Represents the web address.

2. InputStreamReader
   Converts byte data into characters.

3. BufferedReader
   Reads text efficiently.

========================================
APPLICATIONS
========================================

- Web communication
- REST API calls
- Distributed systems
- Client-server applications

========================================
*/ 