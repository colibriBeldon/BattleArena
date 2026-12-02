
import java.util.Scanner;
import ClientServer.Server;
class Main {
    static void main(String[] args) {

        Server server = new Server();
        Thread serverThread = new Thread(server);
        serverThread.start();
        while (true) {
            Scanner scanner = new Scanner(System.in);

            showStartMenu(scanner, server);

            String playerName;
            System.out.println("Skriv ditt namn:");
            while (true) {
                InputValidation inputValidation = new InputValidation();
                playerName = scanner.nextLine();
                if (playerName.isEmpty()) {
                    System.out.println("Namnet får inte var tomt");
                    continue;
                }
                if (inputValidation.isAlpha(playerName)) {
                    break;
                }
                System.out.println("Namnet du skrev in är inte giltigt. Får bara innehålla bokstäver");
            }

            Boxers player = CharacterSelection.choosePlayerCharacter(scanner, playerName);
            Boxers computer = CharacterSelection.chooseComputerCharacter();


            Game game = new Game(player, computer, scanner);
            game.start();
        }
    }


    static void showStartMenu(Scanner scanner, Server server) {
        while (true) {
            System.out.println("Välj ett alternativ:");
            System.out.println("1. Starta spel");
            System.out.println("2. Läsa spelresultat");
            String choice = scanner.nextLine().strip();

            if (choice.equals("1")) {
                return;
            } else if (choice.equals("2")) {
                server.readResults();
            } else {
                System.out.println("Du måste välja 1 eller 2.");
            }
        }
    }

}
