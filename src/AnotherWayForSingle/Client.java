package Practice;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client  {
    public static void main(String [] args) throws UnknownHostException ,IOException{
        // for connection
        Socket socket = null;
        // for taking input and output faster
        BufferedReader bufferedReader = null;
        BufferedWriter bufferedWriter = null;

        InputStreamReader inputStreamReader = null;
        OutputStreamWriter outputStreamReader = null;
        try {
            int port = 8010;
            socket = new Socket("localhost", port);
            // for reading and writing outputs
          inputStreamReader = new InputStreamReader(socket.getInputStream());
          outputStreamReader = new OutputStreamWriter(socket.getOutputStream());
            // for reducing the time
            bufferedReader = new BufferedReader(inputStreamReader);
            bufferedWriter = new BufferedWriter(outputStreamReader);

            // scanner for scanning or taking inputs from keyboard
            Scanner sc = new Scanner(System.in);

            while(true){
                System.out.print("Enter the message to Send : ");
                String msgToSend = sc.nextLine();
                // To Send owr msg
                bufferedWriter.write(msgToSend);
                bufferedWriter.newLine();
                bufferedWriter.flush();


                // to read the response
                System.out.println("Server has send : " +  bufferedReader.readLine());
                if(msgToSend.equalsIgnoreCase("BYE")){
                    break;
                }
            }


        } catch (
                IOException ex) {
            ex.printStackTrace();
        }
        finally{
            if(socket != null){
                socket.close();
            }if(bufferedWriter != null){
                bufferedWriter.close();
            }if(bufferedReader != null){
                bufferedReader.close();
            }if(inputStreamReader != null){
                inputStreamReader.close();
            }if(outputStreamReader != null){
                outputStreamReader.close();
            }

        }
    }
}
