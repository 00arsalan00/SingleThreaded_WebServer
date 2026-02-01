Important Concepts used:

ServerSocket: Binds to a port and waits for client connections.

accept(): Blocking call that creates a new Socket when a client connects.

Socket (Client Side): Actively initiates a TCP connection to a server.

Socket (Server Side): Represents a single connected client.

InetAddress: Java abstraction for IP address resolution.

DNS Resolution: Mapping hostnames like localhost to IP addresses.

Checked Exceptions: Java mechanism enforcing handling of I/O failures at compile time.

IOException: Signals failures in input/output or network operations.

getInputStream(): Retrieves raw byte stream coming from the socket.

getOutputStream(): Retrieves raw byte stream going to the socket.

Byte Stream: Low-level stream handling raw binary data.

Character Stream: Stream that interprets bytes as characters.

InputStreamReader: Converts byte streams into character streams.

BufferedReader: Buffers input to enable efficient line-by-line reading.

PrintWriter: Sends formatted text data over a stream.

Auto-Flush: Automatically sends buffered data after each println() call.

Line-Based Protocol: Communication where messages end with newline characters.

Blocking Read (readLine): Waits until a full line of data is received.

Graceful Shutdown: Closing streams and sockets to release OS resources safely.



What Is Actually Happening:
Server start
↓
ServerSocket.bind(8010)
↓
ServerSocket.accept()  ← BLOCKING
↓
Client starts
↓
Client Socket.connect(127.0.0.1:8010)
↓
TCP 3-way handshake
↓
Server accept() unblocks
↓
Socket created (server side)
↓
Streams created
↓
Data exchange
↓
Socket close


Executing Steps:

First Compile Both Files: javac Server.java Client.java

Now run Server.java: java Server
Expected Output on t1: Server is listening on port: 8010

On other terminal run Client.java: java Client
Expected Output on t2:  Server says: Hello from Server

Expected Output on t1: Connected to: /127.0.0.1:60682

After 20 seconds
Expected Output on t1: 
    java.net.SocketTimeoutException: Accept timed out
        at java.base/sun.nio.ch.NioSocketImpl.timedAccept(NioSocketImpl.java:701)
        at java.base/sun.nio.ch.NioSocketImpl.accept(NioSocketImpl.java:745)
        at java.base/java.net.ServerSocket.implAccept(ServerSocket.java:698)
        at java.base/java.net.ServerSocket.platformImplAccept(ServerSocket.java:663)
        at java.base/java.net.ServerSocket.implAccept(ServerSocket.java:639)
        at java.base/java.net.ServerSocket.implAccept(ServerSocket.java:585)
        at java.base/java.net.ServerSocket.accept(ServerSocket.java:543)
        at Server.run(Server.java:19)
        at Server.main(Server.java:38)