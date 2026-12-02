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
        while (player.getHp() > 0 && computer.getHp() > 0) {
            round++;
            Action playerAction =  ActionSelection.choosePlayerAction(scanner);
            BattleService.performAction(player, computer, playerAction);

            if (computer.getHp() == 0) {
                break;
            }
            Action computerAction = ActionSelection.chooseRandomAction();

            BattleService.performAction(computer, player, computerAction
            );
        }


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
