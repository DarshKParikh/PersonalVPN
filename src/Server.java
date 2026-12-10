import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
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

            try (Socket connection = listener.accept();
                 BufferedReader reader = new BufferedReader(
                         new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                 BufferedWriter writer = new BufferedWriter(
                         new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8))) {
                System.out.println("Accepted connection from " + connection.getRemoteSocketAddress());

                String message = reader.readLine();
                if (message == null) {
                    throw new EOFException("Client closed the connection before sending a message");
                }
                System.out.println("Received: " + message);

                writer.write("Echo: " + message + "\n");
                writer.flush();
            }
        }
    }
}
