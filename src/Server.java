import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Server {
    public static void main(String[] args) throws IOException {
        try (ServerSocket listener = new ServerSocket()) {
            listener.bind(new InetSocketAddress("127.0.0.1", 50555));
            System.out.println("Listening on 127.0.0.1:50555");

            while (true) {
                Socket connection = listener.accept();
                System.out.println("Accepted connection from " + connection.getRemoteSocketAddress());
                Thread.startVirtualThread(() -> handleConnection(connection));
            }
        }
    }

    private static void handleConnection(Socket connection) {
        try (connection;
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
             BufferedWriter writer = new BufferedWriter(
                     new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8))) {
            String message;
            while ((message = reader.readLine()) != null) {
                System.out.println("Received: " + message);

                writer.write("Echo: " + message + "\n");
                writer.flush();
            }
        } catch (IOException exception) {
            System.err.println("Connection to " + connection.getRemoteSocketAddress()
                    + " failed: " + exception.getMessage());
        }
    }
}
