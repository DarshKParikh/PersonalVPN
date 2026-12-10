import java.io.IOException;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws IOException {
        try (Socket connection = new Socket("127.0.0.1", 50555)) {
            System.out.println("Connected to " + connection.getRemoteSocketAddress());
        }
    }
}
