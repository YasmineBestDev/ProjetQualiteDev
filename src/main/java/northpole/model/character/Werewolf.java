package northpole.model.character;
import northpole.model.ability.FantasticBeing;

/**
 * @author Adam Mankai, Djebir Yasmine
 */
public final class Werewolf extends Creature implements  FantasticBeing {
    
    private Sex sex;
    private Age ageCategory;
    private int strength;
    private int impulsivenessFactor;
    private int dominationsExercised;
    private int dominationsSuffered;
    private char rank;
    private Pack pack;
    private Colony colony;
    private String location;
    private boolean isHuman;

    public Werewolf(String name, char gender, int age, Age ageCategory, Sex sex) {
        super(name, gender, age);
        this.sex = sex;
        this.ageCategory = ageCategory;
        this.rank = 'γ';
    }

    public Sex getSex(){
        return this.sex;
    }

    public Age getAgeCategory(){
        return this.ageCategory;
    }

    public int getStrength(){
        return this.strength;   
    }

    public int getImpulsivenessFactor(){
        return this.impulsivenessFactor;
    }

    public int getDominationsExercised(){
        return this.dominationsExercised;
    }

    public int getDominationsSuffered(){
        return this.dominationsSuffered;
    }

    public char getRank(){
        return this.rank;
    }

    public Pack getPack(){
        return this.pack;
    }

    public Colony getColony(){
        return this.colony;
    }

    public String getLocation(){
        return this.location;
    }

    public boolean getIsHuman(){
        return this.isHuman;
    }

    public Colony getColony(){
        return this.colony;
    }

    public String getLocation(){
        return this.location;
    }

    public int computeLevel(){
        return this.level;
    }

    public int computeDominanceFactor(){
        return this.dominationsExercised - this.dominationsSuffered;
    }

    public boolean isLone(){
        return (this.getPack()==null);
    }

    public boolean isAlpha(){
        return (this.rank=='α');
    }

    public boolean isOmega(){
        return (this.rank=='ω');
    }

    public boolean canHowl(){
        /* Compléter */
    }

    public boolean canHear(){
        /* Compléter */
    }

    public Howl howl(HowlType type){
        if (!this.isLone() || this.canHowl()){
            System.out.println(HowlType.PACK_BELONGING);
        }
        else {
            /* Compléter */
        }
    }

    public void listen(Howl howl){
        /* Compléter */
    }

    public boolean dominate(Werewolf target){
        /* Compléter */
    }

    public void acceptSubmission(Werewolf aggressor){
        /* Compléter */
    }

    public void showAggressivity(Werewolf aggressor){
        /* Compléter */
    }

    public void lowerRank(){
        /* Compléter */
    }

    public void joinPack(Pack pack){
        /* Compléter */
    }

    public void leavePack(){
        /* Compléter */
    }

    public void goHuman(){
        /* Compléter */
    }

    public void grow(){
        /* Compléter */
    }

    public String toString(){
        /* Compléter */
    }

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    @Override
    public String makeASound() {
        return "AOUUUUUUU !!";
    }
}