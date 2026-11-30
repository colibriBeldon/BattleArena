package ClientServer;


import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Server  implements Runnable{

    Path path = Path.of( "C:\\Users\\Dator\\IdeaProjects\\Battle Arena\\src\\ClientServer\\SpelResultat");

    @Override
     public void run() {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server started");
            while (true) {
                System.out.println("Väntar på nästa klient");
                try (Socket client = serverSocket.accept()) {

                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(client.getInputStream()));
                    System.out.println("Client connected");
                    String messaage;

                    while ((messaage = bufferedReader.readLine()) != null) {
                        // save message to file
                        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8,
                                StandardOpenOption.CREATE, StandardOpenOption.APPEND)){
                            writer.write(messaage);
                            writer.newLine();
                        } catch (IOException e) {
                            System.out.println("Could not save result");
                            System.out.println(e.getMessage());
                        }
                    }

                    System.out.println("Client disconnected");
                } catch (IOException e) {
                    System.out.println("Server error " + e.getMessage());
                }

            }
        }
        catch (IOException e) {
            System.out.println("Server error " + e.getMessage());
        }
    }
    public void readResults(){
        System.out.println("read results");
        try(BufferedReader reader = Files.newBufferedReader(path,StandardCharsets.UTF_8)) {
            System.out.println("Tidigare Resultat");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println("Couldn't read file");
        }
    }
}
