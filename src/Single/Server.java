package Single;


//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    void run() throws IOException {
        try {
            short port = 8010;
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(10000);

            while(true) {
                System.out.println("Server is up and Running !!");
                System.out.println("Server is Listning From port : " + port);
                Socket socket = serverSocket.accept();
                System.out.println("Socket accept connection" + String.valueOf(socket.getRemoteSocketAddress()));
                PrintWriter printWriter = new PrintWriter(socket.getOutputStream());
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                printWriter.print("Hello From Server !!");
                printWriter.close();
                bufferedReader.close();
                socket.close();
            }
        } catch (IOException var6) {
            var6.printStackTrace();
        }
    }

    public static void main(String[] var0) {
        try {
            Server var1 = new Server();
            var1.run();
        } catch (Exception var2) {
            var2.printStackTrace();
        }

    }
}
