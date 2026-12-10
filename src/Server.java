import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws IOException {
        try (ServerSocket listener = new ServerSocket()) {
            listener.bind(new InetSocketAddress("127.0.0.1", 50555));
            System.out.println("Listening on 127.0.0.1:50555");

            try (Socket connection = listener.accept()) {
                System.out.println("Accepted connection from " + connection.getRemoteSocketAddress());
            }
        }
    }
}
