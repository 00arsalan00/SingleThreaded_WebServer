import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public void run() throws IOException {
        int port = 8010;

        InetAddress address = InetAddress.getByName("localhost");

        // Create TCP client socket and connect to server
        Socket socket = new Socket(address, port);

        // Output stream (client → server)
        PrintWriter toSocket = new PrintWriter(
                socket.getOutputStream(), true);

        // Input stream (server → client)
        BufferedReader fromSocket = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        // Send message to server
        toSocket.println(
                "Hello from Client " + socket.getLocalSocketAddress());

        // Read response from server
        String response = fromSocket.readLine();
        System.out.println("Server says: " + response);

        fromSocket.close();
        toSocket.close();
        socket.close();
    }

    public static void main(String[] args) {
        Client client = new Client();
        try {
            client.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
