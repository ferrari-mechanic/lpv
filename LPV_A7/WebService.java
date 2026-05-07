import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;

public class WebService {

    public static void main(String[] args) throws Exception {

        // ===== CREATE HTTP SERVER =====

        // Create server at port 8000
        HttpServer server = HttpServer.create(
                new InetSocketAddress(8000), 0
        );


        // ==================================================
        // 1. ADDITION SERVICE
        // URL Example:
        // http://localhost:8000/add?a=10&b=20
        // ==================================================

        server.createContext("/add", exchange -> {

            // Get query string from URL
            String query = exchange.getRequestURI().getQuery();

            // Split parameters using '&'
            String[] params = query.split("&");

            // Extract values
            int a = Integer.parseInt(params[0].split("=")[1]);
            int b = Integer.parseInt(params[1].split("=")[1]);

            // Perform addition
            int result = a + b;

            // Prepare response
            String response = "Sum = " + result;

            // Send response to client
            sendResponse(exchange, response);
        });


        // ==================================================
        // 2. SIMPLE INTEREST SERVICE
        // URL Example:
        // http://localhost:8000/interest?p=1000&r=10&t=2
        // ==================================================

        server.createContext("/interest", exchange -> {

            // Get query parameters
            String query = exchange.getRequestURI().getQuery();

            // Split parameters
            String[] params = query.split("&");

            // Extract values
            double p = Double.parseDouble(params[0].split("=")[1]);
            double r = Double.parseDouble(params[1].split("=")[1]);
            double t = Double.parseDouble(params[2].split("=")[1]);

            // Calculate simple interest
            double result = (p * r * t) / 100;

            // Create response
            String response = "Simple Interest = " + result;

            // Send response
            sendResponse(exchange, response);
        });


        // ==================================================
        // 3. HELLO USER SERVICE
        // URL Example:
        // http://localhost:8000/hello?name=Rahul
        // ==================================================

        server.createContext("/hello", exchange -> {

            // Get query string
            String query = exchange.getRequestURI().getQuery();

            // Split parameters
            String[] params = query.split("&");

            // Extract username
            String name = params[0].split("=")[1];

            // Greeting message
            String response = "Hello " + name;

            // Send response
            sendResponse(exchange, response);
        });


        // ==================================================
        // 4. MILES TO KM CONVERSION SERVICE
        // URL Example:
        // http://localhost:8000/convert?miles=5
        // ==================================================

        server.createContext("/convert", exchange -> {

            // Read query string
            String query = exchange.getRequestURI().getQuery();

            // Split parameters
            String[] params = query.split("&");

            // Extract miles value
            double miles = Double.parseDouble(
                    params[0].split("=")[1]
            );

            // Convert miles to kilometers
            double result = miles * 1.609;

            // Prepare response
            String response = "KM = " + result;

            // Send response
            sendResponse(exchange, response);
        });


        // ===== START SERVER =====

        server.start();

        System.out.println(
                "Server running at http://localhost:8000"
        );
    }


    // ==================================================
    // COMMON RESPONSE METHOD
    // ==================================================

    // Sends response back to client
    private static void sendResponse(
            HttpExchange exchange,
            String response
    ) throws IOException {

        // Send HTTP status code 200 (OK)
        exchange.sendResponseHeaders(
                200,
                response.length()
        );

        // Write response to output stream
        exchange.getResponseBody()
                .write(response.getBytes());

        // Close connection
        exchange.close();
    }
}


/*
====================================================
EXPLANATION OF WEB SERVICE PROGRAM
====================================================

1. This program creates a simple
   HTTP Web Server in Java.

2. The server listens on PORT 8000.

3. Different services are created
   using different URL paths.

4. Clients send requests using URLs.

5. Server processes the request
   and sends back a response.

====================================================
WHAT IS A WEB SERVICE?
====================================================

A Web Service allows communication
between CLIENT and SERVER over HTTP.

Client:
Sends request

Server:
Processes request and sends response

====================================================
SERVER CREATION
====================================================

HttpServer server =
HttpServer.create(new InetSocketAddress(8000), 0);

- Creates HTTP server
- Runs on port 8000

====================================================
SERVICES CREATED
====================================================

1. /add
   Performs addition

Example:
http://localhost:8000/add?a=10&b=20

Output:
Sum = 30

----------------------------------------------------

2. /interest
   Calculates simple interest

Example:
http://localhost:8000/interest?p=1000&r=10&t=2

Formula:

SI = (P × R × T) / 100

Output:
Simple Interest = 200

----------------------------------------------------

3. /hello
   Greets user

Example:
http://localhost:8000/hello?name=Rahul

Output:
Hello Rahul

----------------------------------------------------

4. /convert
   Converts miles to kilometers

Example:
http://localhost:8000/convert?miles=5

Output:
KM = 8.045

====================================================
HOW PARAMETERS ARE EXTRACTED
====================================================

Example URL:

http://localhost:8000/add?a=10&b=20

Query string becomes:

a=10&b=20

split("&")
separates parameters

split("=")
extracts values

====================================================
COMMON RESPONSE METHOD
====================================================

sendResponse(exchange, response);

This method:

1. Sends HTTP status code
2. Writes response to client
3. Closes connection

This avoids repeated code.

====================================================
HTTP STATUS CODE
====================================================

200 → Request successful

====================================================
APPLICATIONS
====================================================

- REST APIs
- Calculator services
- Unit converters
- Banking systems
- Distributed applications

====================================================
ADVANTAGES
====================================================

- Simple implementation
- Lightweight web server
- Easy client-server communication
- Reusable response method

====================================================
*/ 