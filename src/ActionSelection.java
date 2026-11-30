import java.util.Random;
import java.util.Scanner;

public class ActionSelection {
public static Action chooseRandomAction(){
    Random random = new Random();
    int choice = random.nextInt(3);
    if (choice == 0){
        return Action.ATTACK;
    } else if (choice == 1){
        return Action.SPECIAL;
    }
        return Action.RECOVER;

}
public static Action choosePlayerAction(Scanner scanner){
    while (true){
        System.out.println("välj handling");
        System.out.println("1. Attack");
        System.out.println("2. Specialförmåga");
        System.out.println("3. Återhämta");

        String choise = scanner.nextLine().strip();
        InputValidation inputValidation = new InputValidation();

        if (!inputValidation.isDigit(choise)) {
            System.out.println("Du måste skriva 1 , 2 eller 3. ");
            continue;

        }
        if (choise.equals("1")){
            return Action.ATTACK;
        }else if (choise.equals("2")) {
            return Action.SPECIAL;
        } else if (choise.equals("3")) {
            return Action.RECOVER;
        }

        System.out.println("Du måste välja 1, 2 eller 3. ");
    }
}
}
