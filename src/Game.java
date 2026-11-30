import java.util.Scanner;
import ClientServer.Client;

public class Game {
    private final Boxers player;
    private final Boxers computer;
    private final Scanner scanner;
    private int round;

    public Game(Boxers player, Boxers computer, Scanner scanner) {
        this.player = player;
        this.computer = computer;
        this.scanner = scanner;
        this.round = 0;
    }
    public void start() {
        while (player.getHp() > 0 && computer.getHp() > 0) { // Medans båda är mer än 0 hp
            round++; // Ny runda = +1
            Action playerAction =  ActionSelection.choosePlayerAction(scanner); // Spelare väljer action
            BattleService.performAction(player, computer, playerAction);

            if (computer.getHp() == 0) {
                break;
            }
            Action computerAction = ActionSelection.chooseRandomAction();

            BattleService.performAction(computer, player, computerAction
            );
        }

        // Spara till fil med Client och server
        String winnerName = "";
        if (player.getHp() == 0) {
            System.out.println(computer.getName() + " vann!");
            winnerName = computer.getName();
        } else {
            System.out.println(player.getName() + " vann!");
            winnerName = player.getName();
        }
        Client client = new Client();
        String saveText = winnerName + " vann efter runda " + round;
        client.saveResult(saveText);

     }
}
