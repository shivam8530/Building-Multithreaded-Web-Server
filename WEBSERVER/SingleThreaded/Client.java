import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public void run() throws IOException {
        int port = 8010; // Change to match your Server port
        InetAddress address = InetAddress.getByName("localhost");

        System.out.println("Connecting to server at " + address + ":" + port);
        Socket socket = new Socket(address, port);
        System.out.println("Connected to server!");

        // Send message to server
        PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        toSocket.println("Hello World from client " + socket.getLocalSocketAddress());

        // Read and print server response
        String line = fromSocket.readLine();
        System.out.println("Server says: " + line);

        // Close resources
        toSocket.close();
        fromSocket.close();
        socket.close();
        System.out.println("Connection closed.");
    }

    public static void main(String[] args) {
        Client client = new Client();
        try {
            client.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
