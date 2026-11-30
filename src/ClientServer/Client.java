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
    public static boolean saveResult(String result) { // skickar resultat till server

        try (Socket socket = new Socket("localhost", 5000)) { // skapar Socket
            PrintWriter printWriter = new PrintWriter(socket.getOutputStream(), true); // skapa object av PrintWriter
            System.out.println("Connected to server"); // printa lyckat

            printWriter.println(result);// Skicka resultat till server
        } catch (IOException e){// om det blir error
            System.out.println("Connection refused");// printa fel
            e.printStackTrace();// printa fel
            return false; // returnera falskt
        }
    return true;// returnera sant om lyckat.


    }
}