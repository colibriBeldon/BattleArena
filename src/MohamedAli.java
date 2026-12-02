import java.util.Random;
public class MohamedAli extends Boxers{
    private boolean noDamage = false;

    private static final int MIN_DAMAGE = 18;
    private static final int MAX_DAMAGE = 22;
    private static final int START_HP = 110;
    public MohamedAli( String name) {
        super(name,MIN_DAMAGE,MAX_DAMAGE,START_HP);

    }


    @Override // Polymorphism
    public void takeDamage(int damage){
        if (noDamage){
            noDamage= false;
            System.out.println(this.getName() +  " tog ingen skada");
            return;
        }

        super.setHp(getHp()-damage);
    }


    @Override
    public void specialAbility(){
        Random r = new Random();
        if (r.nextBoolean()){
            noDamage= true;
        }
    }


/*### Ali – snabbhet

- **HP:** 100
- **Vanlig attack – Snabb jabb:** gör slumpmässigt 8–12 skada.
- **Specialförmåga – Fotarbete:** nästa attack mot Ali har 50 % chans att missa.

}*/




}
