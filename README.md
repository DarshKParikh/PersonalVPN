# PersonalVPN

A Java portfolio project for learning how a VPN works, from a TCP connection to an authenticated, encrypted tunnel that can be reached over the internet.

## Build and run

With JDK 21 installed, open the repository folder in VS Code and run these commands in its terminal.

```sh
javac -d out src/Main.java
java -cp out Main
```

The program should print `PersonalVPN setup OK`.

### Local TCP message exchange

Compile both programs from the repository folder, then start the server.

```sh
javac -d out src/Server.java src/Client.java
java -cp out Server
```

Once the server prints `Listening on 127.0.0.1:50555`, open a second terminal in the repository folder and run the client.

```sh
java -cp out Client
```

In the client terminal, type `First message` and press Enter. Wait for `Received: Echo: First message`, then send `Second message`. The server should show two `Received:` lines and a single `Accepted connection` line.

On macOS, press Ctrl+D at the start of an empty line in the client terminal to end input. Both programs then exit. Start the server again before the next session.

## Development roadmap

1. **Project setup and Git repository (complete).** Git and JDK 21 are available, and the starter program compiles and runs.
2. **TCP client-server connection (complete).** The Java client and server connected successfully from two terminals.
3. **Bidirectional data transmission (complete).** Verified in two terminals that the server received a line from the client and echoed it back over the same TCP connection.
4. **Continuous connections and multiple clients (in progress).** Keep one TCP connection open for multiple messages, then support multiple clients at once.
5. **Communication between physical devices.** Test the client and server on separate devices on a local network. The Samsung Galaxy J3 is an optional local-server experiment.
6. **Encryption and authentication.** Use established security protocols and libraries to protect traffic and authenticate peers.
7. **Network tunnelling and IP packet forwarding.** Carry IP packets through the tunnel and route them at the server.
8. **Server hosting and global connectivity.** Deploy the server and test access from outside the local network.
9. **Graphical user interface.** Add controls for connecting, disconnecting, and viewing connection status.
10. **Security, performance and testing.** Review the security design, measure performance, and test failure and recovery scenarios.

Test each phase before moving to the next one.
