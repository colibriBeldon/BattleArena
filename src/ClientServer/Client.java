package ClientServer;


import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ProtocolFamily;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static boolean saveResult(String result) {

        try (Socket socket = new Socket("127.0.0.1", 5000)) {
            PrintWriter printWriter = new PrintWriter(socket.getOutputStream(), true);
            System.out.println("Connected to server");

            printWriter.println(result);
        } catch (IOException e){
            System.out.println("Connection refused");
            e.printStackTrace();
            return false;
        }
    return true;


    }
}