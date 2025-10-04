package Practice;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) throws UnknownHostException, IOException {
        // for connection
        int port = 8010;
        Socket socket = null;
        ServerSocket serverSocket = null;
        serverSocket = new ServerSocket(port);
        // for taking input and output faster
        BufferedReader bufferedReader = null;
        BufferedWriter bufferedWriter = null;

        InputStreamReader inputStreamReader = null;
        OutputStreamWriter outputStreamReader = null;
        try {
            socket = serverSocket.accept();
            // for reading and writing outputs
            inputStreamReader = new InputStreamReader(socket.getInputStream());
            outputStreamReader = new OutputStreamWriter(socket.getOutputStream());
            // for reducing the time
            bufferedReader = new BufferedReader(inputStreamReader);
            bufferedWriter = new BufferedWriter(outputStreamReader);

            // scanner for scanning or taking inputs from keyboard
            Scanner sc = new Scanner(System.in);

            while (true) {
                String msgFromClient = bufferedReader.readLine();
                System.out.println("Msg from Client is : " + msgFromClient);


                bufferedWriter.write("Message Received");
                bufferedWriter.newLine();
                bufferedWriter.flush();

                // to read the response
                if (msgFromClient.equalsIgnoreCase("BYE")) {
                    break;
                }


            }

            System.out.println("Msg from Client Server is closing ");
            socket.close();
            serverSocket.close();
            bufferedWriter.close();
            bufferedReader.close();
            inputStreamReader.close();
            outputStreamReader.close();
        } catch (
                IOException ex) {
            ex.printStackTrace();
        }
    }
}

