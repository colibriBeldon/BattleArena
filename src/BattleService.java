public class BattleService {


        public static void performAction(
                Boxers actor,
                Boxers target,
                Action action
        ) {
            if (action == Action.ATTACK) {
                performAttack(actor, target);
            } else if (action == Action.SPECIAL) {
                actor.specialAbility();
            } else if (action == Action.RECOVER) {
                actor.recover();
            }
        }

        private static void performAttack(
                Boxers attacker,
                Boxers defender
        ) {
            int damage = attacker.attack();
            int oldHp = defender.getHp(); //90

            defender.takeDamage(damage);// 90-10 = 80

            int actualDamage = oldHp - defender.getHp(); //90 - 90 = 0

            if (actualDamage == 0 && damage > 0) {
                System.out.println(
                        attacker.getName() + " attackerade " +
                                defender.getName() + ", men attacken undveks."
                );
            } else {
                System.out.println(
                        attacker.getName() + " attackerade " +
                                defender.getName() + " och gjorde " +
                                actualDamage + " skada."
                );
            }

            printStatus(attacker, defender);
        }

        private static void printStatus(
                Boxers first,
                Boxers second
        ) {
            System.out.println(
                    first.getName() + " HP: " + first.getHp()
            );
            System.out.println(
                    second.getName() + " HP: " + second.getHp()
            );
        }
    }


/*utföra attacker
utföra specialförmågor
skriva ut resultat
visa HP*/