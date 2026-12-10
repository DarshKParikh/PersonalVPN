import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Client {
    public static void main(String[] args) throws IOException {
        try (Socket connection = new Socket("127.0.0.1", 50555);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
             BufferedWriter writer = new BufferedWriter(
                     new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8));
             BufferedReader terminal = new BufferedReader(
                     new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            System.out.println("Connected to " + connection.getRemoteSocketAddress());
            System.out.println("Type a message and press Enter.");

            String message;
            while ((message = terminal.readLine()) != null) {
                writer.write(message + "\n");
                writer.flush();

                String reply = reader.readLine();
                if (reply == null) {
                    throw new EOFException("Server closed the connection before replying");
                }
                System.out.println("Received: " + reply);
            }
        }
    }
}
