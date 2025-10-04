package Single;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    void run() throws UnknownHostException, IOException {
        short port = 8010;

        InetAddress address = InetAddress.getByName("localhost");
        Socket socket = new Socket(address, port);

        PrintWriter printWriter = new PrintWriter(socket.getOutputStream());
        BufferedReader var5 = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        printWriter.println("Hello from Client !!");
        String line = var5.readLine();
        System.out.println("Response from Server is : " + line);

        printWriter.close();
        var5.close();
        socket.close();
    }

    public static void main(String[] var0) {
        try {
            Client c1 = new Client();
            c1.run();
        } catch (Exception var2) {
            var2.printStackTrace();
        }

    }
}
