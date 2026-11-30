package ClientServer;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void saveResult() throws IOException, InterruptedException {
        Server server = new Server();
        Thread.sleep(1000);
        Thread serverThreads = new Thread(server);
        serverThreads.start();

        long bytes = Files.size(Path.of("src/ClientServer/SpelResultat"));
        Client client = new Client();
        String saveText = "Sem vann efter runda 10\n ";
        client.saveResult(saveText);
        Thread.sleep(1000);
        serverThreads.interrupt();

        long bytesAfter = Files.size(Path.of("src/ClientServer/SpelResultat"));
        System.out.println("Sista");
        System.out.println(bytes + " " + bytesAfter);
        assertTrue(bytes < bytesAfter);

    }
}