package Multi;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try {
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello From the server");
                toClient.close();
                clientSocket.close();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        };
    }

    public static void main(String[] args) throws IOException {
        Server server = new Server();
        int port = 8010;
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server is Listening on port: " + port);

            while (true) {
                Socket acceptSocket = serverSocket.accept();
                System.out.println("New client connected: " + acceptSocket.getInetAddress());

                Thread thread = new Thread(() -> server.getConsumer().accept(acceptSocket));
                thread.start();
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


}
