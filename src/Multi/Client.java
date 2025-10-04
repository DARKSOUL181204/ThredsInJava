package Multi;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Client {

public  Runnable getRunnable() {
return new Runnable(){
        @Override
        public void run(){
            try {
                short port = 8010;

                InetAddress address = InetAddress.getByName("localhost");
                Socket socket = new Socket(address, port);

                PrintWriter printWriter = new PrintWriter(socket.getOutputStream());
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                printWriter.println("Hello from Client !!");
                String line = bufferedReader.readLine();
                System.out.println("Response from Server is : " + line);

                printWriter.close();
                bufferedReader.close();
                socket.close();


            } catch (IOException var6) {
                var6.printStackTrace();
            }
        }
    };


    }

    public static void main(String []args){
        Client client = new Client();
        for(int i=0;i<100;i++){
            try{
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            }catch(Exception e ){
                e.printStackTrace();
            }
        }
    }
}
