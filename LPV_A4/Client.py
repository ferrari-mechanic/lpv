# =========================================
# STEP 1 : IMPORT LIBRARIES
# =========================================

# socket -> for network communication
import socket

# time -> to get current clock time
import time


# MEMORY TRICK:
# socket = communication
# time   = clock



# =========================================
# STEP 2 : SERVER DETAILS
# =========================================

# FOR SAME MACHINE:
# localhost IP
SERVER_IP = '127.0.0.1'


# FOR DIFFERENT MACHINES:
# Replace with actual server IP
# Example:
# SERVER_IP = '192.168.1.5'


# Port number must match server
PORT = 5000


# MEMORY TRICK:
# Client must know:
# 1. Server IP
# 2. Server PORT



# =========================================
# STEP 3 : CREATE CLIENT SOCKET
# =========================================

# Create socket object
client = socket.socket()


# MEMORY TRICK:
# socket() creates communication endpoint



# =========================================
# STEP 4 : CONNECT TO SERVER
# =========================================

# Connect client to server
client.connect((SERVER_IP, PORT))

print("Connected to Server")


# MEMORY TRICK:
# connect() = dialing the server



# =========================================
# STEP 5 : WAIT FOR SERVER MESSAGE
# =========================================

# Receive server message
msg = client.recv(1024)

# Convert bytes -> string
msg = msg.decode()

print("Message from Server :", msg)


# WHY decode() ?
# Network transfers bytes
# decode converts bytes -> readable text


# MEMORY TRICK:
# receive -> decode



# =========================================
# STEP 6 : CHECK REQUEST
# =========================================

# Server asks for time
if msg == "SEND_TIME":

    # Get current client clock time
    client_time = time.time()

    print("\nOld Client Time :", client_time)


    # MEMORY TRICK:
    # time.time()
    # returns seconds since Jan 1 1970



    # =========================================
    # STEP 7 : SEND CLIENT TIME
    # =========================================

    # Convert float -> string -> bytes
    client.send(str(client_time).encode())


    # WHY encode() ?
    # send() only accepts bytes


    # MEMORY TRICK:
    # send -> encode



    # =========================================
    # STEP 8 : RECEIVE ADJUSTMENT
    # =========================================

    # Receive adjustment from server
    adjustment = float(client.recv(1024).decode)

    # bytes -> string -> float

    print("Adjustment Received :", adjustment)


    # MEMORY TRICK:
    # recv -> decode -> float



    # =========================================
    # STEP 9 : ADJUST CLIENT CLOCK
    # =========================================

    # Logical clock adjustment
    new_time = client_time + adjustment

    print("New Client Time :", new_time)


    # IMPORTANT:
    # This does NOT change real system clock
    # It only simulates synchronization



# =========================================
# STEP 10 : CLOSE CONNECTION
# =========================================

client.close()


# WHY close() ?
# Properly ends communication
# Releases socket resources