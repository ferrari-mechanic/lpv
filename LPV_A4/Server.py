# =========================================
# STEP 1 : IMPORT LIBRARIES
# =========================================

# socket -> for network communication
import socket

# time -> to get current clock time
import time


# MEMORY TRICK:
# Socket = talking between machines
# Time   = getting clock values



# =========================================
# STEP 2 : SERVER CONFIGURATION
# =========================================

# 0.0.0.0 means:
# accept connections from ANY IP
HOST = '0.0.0.0'

# Port number for communication
PORT = 5000


# MEMORY TRICK:
# IP = house address
# PORT = room number



# =========================================
# STEP 3 : CREATE SERVER SOCKET
# =========================================

# Create socket object
server = socket.socket()

# Bind socket with IP + PORT
server.bind((HOST, PORT))

# Listen for incoming client
server.listen(1)


# MEMORY TRICK:
# socket()  -> create phone
# bind()    -> assign number
# listen()  -> wait for calls



# =========================================
# STEP 4 : WAIT FOR CLIENT
# =========================================

print("Server waiting for connection...")

# accept() returns:
# conn  -> communication socket
# addr  -> client address
conn, addr = server.accept()

print("Connected to:", addr)


# MEMORY TRICK:
# accept() = picking up the call



# =========================================
# STEP 5 : GET SERVER TIME
# =========================================

# Current server clock time
server_time = time.time()

print("\nServer Time :", server_time)


# MEMORY TRICK:
# time.time() gives:
# seconds since Jan 1 1970



# =========================================
# STEP 6 : ASK CLIENT FOR TIME
# =========================================

# Send message to client
conn.send("SEND_TIME".encode())


# WHY encode() ?
# Network only sends bytes
# encode() converts string -> bytes


# MEMORY TRICK:
# encode() before sending
# decode() after receiving



# =========================================
# STEP 7 : RECEIVE CLIENT TIME
# =========================================

# Receive data from client
data = conn.recv(1024)

# Convert bytes -> string
data = data.decode()

# Convert string -> float
client_time = float(data)

print("Client Time :", client_time)


# MEMORY TRICK:
# recv -> decode -> convert



# =========================================
# STEP 8 : BERKELEY ALGORITHM
# =========================================

# Calculate average time
avg_time = (server_time + client_time) / 2

print("Average Time :", avg_time)


# Berkeley Formula:

#            Server + Client
# Average = -----------------
#                   2


# VISUAL MEMORY:

#  Server Clock ----\
#                    ---> Average
#  Client Clock ----/



# =========================================
# STEP 9 : CALCULATE CLIENT ADJUSTMENT
# =========================================

# Difference between average and client
adjustment = avg_time - client_time

print("Adjustment Sent :", adjustment)


# CASES:

# Positive adjustment:
# client clock is slow

# Negative adjustment:
# client clock is fast



# =========================================
# STEP 10 : ADJUST SERVER CLOCK
# =========================================

# Logical new server time
server_new_time = server_time + (avg_time - server_time)

print("\nNew Server Time :", server_new_time)


# IMPORTANT:
# This DOES NOT change real OS clock
# It only simulates synchronization



# =========================================
# STEP 11 : SEND ADJUSTMENT TO CLIENT
# =========================================

# Convert adjustment to string
# then bytes
conn.send(str(adjustment).encode())


# MEMORY TRICK:
# send always needs:
# string -> encode()



# =========================================
# STEP 12 : CLOSE CONNECTION
# =========================================

conn.close()
server.close()


# WHY close() ?
# Frees network resources
# Ends communication properly