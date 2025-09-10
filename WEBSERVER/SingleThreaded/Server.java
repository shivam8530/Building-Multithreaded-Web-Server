import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Server {

    public void run() throws IOException {
        int port = 8010;
        ServerSocket serverSocket = new ServerSocket(port);
        serverSocket.setSoTimeout(20000); // 20 seconds timeout
        System.out.println("Server started. Listening on port: " + port);

        while (true) {
            try {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Connected to " + clientSocket.getRemoteSocketAddress());

                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader fromClient = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));

                // Send response
                toClient.println("Hello World from the server");
                System.out.println("Message sent to client.");

                // Close connection
                clientSocket.close();
            } catch (SocketTimeoutException e) {
                System.out.println("No client connected within timeout. Server shutting down...");
                break; // Exit loop when timeout occurs
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        serverSocket.close();
        System.out.println("Server stopped.");
    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
