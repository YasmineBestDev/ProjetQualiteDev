package northpole.model.character;

import northpole.model.ability.FantasticBeing;
import northpole.model.howl.Howl;
import northpole.model.howl.HowlType;
import northpole.model.pack.Pack;

import java.util.Random;

/**
 * A wolf in human's clothing: a werewolf with its strength, rank, level and pack.
 *
 * @author Adam Mankai, Djebir Yasmine
 */
public final class Werewolf extends Creature implements FantasticBeing {

    // Les symboles de rang : '-' veut dire "pas de rang" (loup solitaire)

    /** Rank symbol of a lone werewolf (it has no pack, so no rank). */
    public static final char NO_RANK = '-';

    /** Rank symbol of the alpha werewolves. */
    public static final char ALPHA = 'α';

    /** Rank symbol of the omega werewolves. */
    public static final char OMEGA = 'ω';

    // Valeurs utilisées quand on ne donne ni la force ni l'impétuosité

    /** Strength given to a werewolf when none is chosen. */
    public static final int DEFAULT_STRENGTH = 50;

    /** Impulsiveness given to a werewolf when none is chosen. */
    public static final int DEFAULT_IMPULSIVENESS = 10;

    // Les points du rang comptent 2 fois dans le niveau
    private static final int RANK_WEIGHT = 2;

    // Paliers de niveau et chances de quitter la meute en devenant humain
    private static final int LOW_LEVEL = 50;
    private static final int MEDIUM_LEVEL = 100;
    private static final int HIGH_LEVEL = 150;
    private static final double LEAVE_CHANCE_LOW_LEVEL = 0.8;
    private static final double LEAVE_CHANCE_MEDIUM_LEVEL = 0.5;
    private static final double LEAVE_CHANCE_HIGH_LEVEL = 0.2;

    private final Sex sex;                  // ne change jamais
    private Age ageCategory;                // jeune, adulte ou vieux : change avec grow()
    private final int strength;             // force du loup
    private final int impulsivenessFactor;  // un loup impétueux attaque plus fort que lui
    private int dominationsExercised;       // nombre de fois où il a dominé un autre loup
    private int dominationsSuffered;        // nombre de fois où il a été dominé
    private char rank = NO_RANK;            // lettre grecque, '-' s'il est solitaire
    private Pack pack;                      // sa meute, null s'il est solitaire

    /**
     * Creates a werewolf with the default strength and impulsiveness.
     *
     * @param name   the name of the werewolf
     * @param gender 'M' for a male, 'F' for a female
     * @param age    the age in years
     */
    public Werewolf(String name, char gender, int age) {
        this(name, gender, age, DEFAULT_STRENGTH, DEFAULT_IMPULSIVENESS);
    }

    /**
     * Creates a werewolf.
     *
     * @param name                the name of the werewolf
     * @param gender              'M' for a male, 'F' for a female
     * @param age                 the age in years
     * @param strength            the strength (0 or more)
     * @param impulsivenessFactor the impulsiveness (0 or more)
     * @throws IllegalArgumentException if the strength or the impulsiveness is negative
     */
    public Werewolf(String name, char gender, int age, int strength, int impulsivenessFactor) {
        super(name, gender, age);
        if (strength < 0 || impulsivenessFactor < 0) {
            throw new IllegalArgumentException("Strength and impulsiveness cannot be negative.");
        }
        // On déduit le sexe et la catégorie d'âge des valeurs données
        this.sex = Sex.fromGender(gender);
        this.ageCategory = Age.fromAge(age);
        this.strength = strength;
        this.impulsivenessFactor = impulsivenessFactor;
    }

    /**
     * Returns the sex of the werewolf.
     *
     * @return the sex
     */
    public Sex getSex() {
        return sex;
    }

    /**
     * Returns the age category of the werewolf (young, adult or old).
     *
     * @return the age category
     */
    public Age getAgeCategory() {
        return ageCategory;
    }

    /**
     * Returns the strength of the werewolf.
     *
     * @return the strength
     */
    public int getStrength() {
        return strength;
    }

    /**
     * Returns the impulsiveness of the werewolf.
     *
     * @return the impulsiveness
     */
    public int getImpulsivenessFactor() {
        return impulsivenessFactor;
    }

    /**
     * Returns how many times the werewolf dominated another one.
     *
     * @return the number of dominations exercised
     */
    public int getDominationsExercised() {
        return dominationsExercised;
    }

    /**
     * Returns how many times the werewolf was dominated.
     *
     * @return the number of dominations suffered
     */
    public int getDominationsSuffered() {
        return dominationsSuffered;
    }

    /**
     * Returns the rank of the werewolf.
     *
     * @return a Greek letter, or '-' if the werewolf is alone
     */
    public char getRank() {
        return rank;
    }

    /**
     * Changes the rank of the werewolf (the pack checks the rank before calling this).
     *
     * @param rank the new rank
     */
    public void setRank(char rank) {
        this.rank = rank;
    }

    /**
     * Returns the pack of the werewolf.
     *
     * @return the pack, or null if the werewolf is alone
     */
    public Pack getPack() {
        return pack;
    }

    // Le niveau du loup

    /**
     * Returns the domination factor: the dominations exercised minus the dominations suffered.
     *
     * @return the domination factor
     */
    public int getDominationFactor() {
        return dominationsExercised - dominationsSuffered;
    }

    /** Points given by the rank: alpha gives the most points, omega gives the least. */
    private int getRankPoints() {
        // Position de la lettre dans "αβγδ...ω" : α est en position 0
        int position = Pack.GREEK_RANKS.indexOf(rank);
        if (position < 0) {
            return 0;
        }
        return Pack.GREEK_RANKS.length() - position;
    }

    /**
     * Returns the level of the werewolf: age bonus + strength + domination factor + rank points.
     *
     * @return the level
     */
    public int getLevel() {
        int level = ageCategory.getLevelBonus();
        level = level + strength;
        level = level + getDominationFactor();
        level = level + getRankPoints() * RANK_WEIGHT;
        return level;
    }

    /**
     * Tells if the werewolf is alone (it has no pack).
     *
     * @return true if the werewolf has no pack
     */
    public boolean isLone() {
        return pack == null;
    }

    /**
     * Tells if the werewolf is an alpha.
     *
     * @return true if the rank is alpha
     */
    public boolean isAlpha() {
        return rank == ALPHA;
    }

    /**
     * Tells if the werewolf is an omega.
     *
     * @return true if the rank is omega
     */
    public boolean isOmega() {
        return rank == OMEGA;
    }

    /**
     * Tells if the werewolf is the alpha female.
     *
     * @return true if the rank is alpha and the sex is female
     */
    public boolean isAlphaFemale() {
        if (rank != ALPHA) {
            return false;
        }
        return sex == Sex.FEMALE;
    }

    // Les hurlements

    /**
     * Tells if the werewolf can howl: a resting werewolf cannot.
     *
     * @return true if the werewolf is not resting
     */
    public boolean canHowl() {
        return !isResting();
    }

    /**
     * Tells if the werewolf can hear a howl: a resting werewolf cannot.
     *
     * @return true if the werewolf is not resting
     */
    public boolean canHear() {
        return !isResting();
    }

    /**
     * Makes the werewolf howl.
     *
     * @param type the type of the howl
     * @return the howl that was emitted
     * @throws IllegalStateException if the werewolf is resting
     */
    public Howl howl(HowlType type) {
        if (!canHowl()) {
            throw new IllegalStateException("A resting werewolf cannot howl.");
        }
        return new Howl(type, this);
    }

    /**
     * Makes the werewolf listen to a howl.
     *
     * @param howl the howl to listen to
     * @return true if the werewolf was able to hear the howl
     */
    public boolean listen(Howl howl) {
        if (howl == null) {
            return false;
        }
        return canHear();
    }

    // La domination

    /**
     * Tells if the werewolf can try to dominate a target: the target must not be too strong.
     *
     * @param target the werewolf to dominate
     * @return true if the attack is allowed
     */
    public boolean canTryToDominate(Werewolf target) {
        // On ne s'attaque pas soi-même
        if (target == this) {
            return false;
        }
        // La femelle α ne peut jamais être dominée
        if (target.isAlphaFemale()) {
            return false;
        }
        // La cible ne doit pas être trop forte (l'impétuosité fait surestimer ses forces)
        int maxStrength = strength + impulsivenessFactor;
        if (target.strength > maxStrength) {
            return false;
        }
        return true;
    }

    /**
     * Tries to dominate another werewolf. If it works, the two werewolves swap their ranks.
     *
     * @param target the werewolf to dominate
     * @return true if the domination succeeds, false if it is not possible or if the target resists
     */
    public boolean dominate(Werewolf target) {
        if (!canTryToDominate(target)) {
            return false;
        }
        // L'agresseur gagne s'il a un meilleur niveau, ou si la cible est ω
        boolean aggressorIsStronger = getLevel() > target.getLevel();
        if (aggressorIsStronger || target.isOmega()) {
            swapRanks(target);
            dominationsExercised++;
            target.dominationsSuffered++;
            return true;
        }
        // Sinon la cible résiste et c'est l'agresseur qui perd la face
        dominationsSuffered++;
        return false;
    }

    /** The two werewolves exchange their ranks. */
    private void swapRanks(Werewolf other) {
        char myRank = rank;
        rank = other.rank;
        other.rank = myRank;
    }

    /** Goes down by one rank, but never reaches omega (omega is declared, not reached). */
    public void lowerRank() {
        int position = Pack.GREEK_RANKS.indexOf(rank);
        // ψ est l'avant-dernière lettre : on ne descend jamais jusqu'à ω, qui se déclare
        int lastNormalRank = Pack.GREEK_RANKS.length() - 2;
        if (position < 0) {
            return;
        }
        if (position >= lastNormalRank) {
            return;
        }
        rank = Pack.GREEK_RANKS.charAt(position + 1);
        resetDominations();
    }

    // Le lien avec la meute

    /**
     * Called by the pack when it adds this werewolf.
     *
     * @param pack the pack that the werewolf joins
     */
    public void joinPack(Pack pack) {
        this.pack = pack;
    }

    /** Asks the pack to remove this werewolf (the pack then calls clearPack). */
    public void leavePack() {
        if (pack != null) {
            pack.removeMember(this);
        }
    }

    /** Called by the pack when it removes this werewolf: back to a lone life. */
    public void clearPack() {
        pack = null;
        rank = NO_RANK;
    }

    /** Sets the dominations exercised and suffered back to zero. */
    public void resetDominations() {
        dominationsExercised = 0;
        dominationsSuffered = 0;
    }

    // La transformation en humain

    /**
     * Returns the chance to leave the pack and the enclosure when turning human.
     * The higher the level, the lower the chance.
     *
     * @return a chance between 0 and 1
     */
    public double getLeaveChance() {
        int level = getLevel();
        if (level < LOW_LEVEL) {
            return LEAVE_CHANCE_LOW_LEVEL;
        }
        if (level < MEDIUM_LEVEL) {
            return LEAVE_CHANCE_MEDIUM_LEVEL;
        }
        if (level < HIGH_LEVEL) {
            return LEAVE_CHANCE_HIGH_LEVEL;
        }
        return 0.0;
    }

    /**
     * Turns the werewolf into a human: by chance, it leaves its pack for good.
     *
     * @param random the source of randomness
     * @return true if the werewolf leaves its pack (and the enclosure)
     */
    public boolean goHuman(Random random) {
        // On tire un nombre entre 0 et 1 : s'il est sous la chance de partir, le loup part
        if (random.nextDouble() < getLeaveChance()) {
            leavePack();
            return true;
        }
        return false;
    }

    // Le vieillissement et l'affichage

    /** Makes the werewolf grow older: it goes to the next age category. */
    public void grow() {
        ageCategory = ageCategory.next();
    }

    @Override
    public String getSummary() {
        String packName = "solitaire";
        if (pack != null) {
            packName = "meute de " + pack.getLocation();
        }
        return super.getSummary() + " | " + ageCategory.getLabel() + " | force " + strength
                + " | rang " + rank + " | niveau " + getLevel() + " | " + packName;
    }

    @Override
    public String toString() {
        return getName() + " (" + rank + ")";
    }

    // Ce qui vient du TD3 (interface FantasticBeing)

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    @Override
    public String makeASound() {
        return "AOUUUUUUU !!";
    }
}