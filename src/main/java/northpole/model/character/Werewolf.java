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

    // Symboles de rang : '-' veut dire "pas de rang" (loup solitaire)
    public static final char NO_RANK = '-';
    public static final char ALPHA = 'α';
    public static final char OMEGA = 'ω';

    // Valeurs utilisées quand on ne précise ni la force ni l'impétuosité
    public static final int DEFAULT_STRENGTH = 50;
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
    private final int impulsivenessFactor;  // un loup impétueux s'attaque à plus fort que lui
    private int dominationsExercised;       // nombre de fois où il a dominé un autre loup
    private int dominationsSuffered;        // nombre de fois où il a été dominé
    private char rank = NO_RANK;            // lettre grecque, '-' s'il est solitaire
    private Pack pack;                      // sa meute, null s'il est solitaire

    // Constructeur simple : force et impétuosité par défaut
    public Werewolf(String name, char gender, int age) {
        this(name, gender, age, DEFAULT_STRENGTH, DEFAULT_IMPULSIVENESS);
    }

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

    public Sex getSex() {
        return sex;
    }

    public Age getAgeCategory() {
        return ageCategory;
    }

    public int getStrength() {
        return strength;
    }

    public int getImpulsivenessFactor() {
        return impulsivenessFactor;
    }

    public int getDominationsExercised() {
        return dominationsExercised;
    }

    public int getDominationsSuffered() {
        return dominationsSuffered;
    }

    public char getRank() {
        return rank;
    }

    public void setRank(char rank) {
        this.rank = rank;
    }

    public Pack getPack() {
        return pack;
    }

    //  Le niveau du loup

    /** Domination factor: the dominations exercised minus the dominations suffered. */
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

    /** Level of the werewolf: age bonus + strength + domination factor + rank points. */
    public int getLevel() {
        int level = ageCategory.getLevelBonus();
        level = level + strength;
        level = level + getDominationFactor();
        level = level + getRankPoints() * RANK_WEIGHT;
        return level;
    }

    public boolean isLone() {
        return pack == null;
    }

    public boolean isAlpha() {
        return rank == ALPHA;
    }

    public boolean isOmega() {
        return rank == OMEGA;
    }

    public boolean isAlphaFemale() {
        if (rank != ALPHA) {
            return false;
        }
        return sex == Sex.FEMALE;
    }

    //  Hurlements

    /** A resting werewolf can neither howl nor hear. */
    public boolean canHowl() {
        return !isResting();
    }

    public boolean canHear() {
        return !isResting();
    }

    public Howl howl(HowlType type) {
        if (!canHowl()) {
            throw new IllegalStateException("A resting werewolf cannot howl.");
        }
        return new Howl(type, this);
    }

    /** @return true if the werewolf was able to hear the howl */
    public boolean listen(Howl howl) {
        if (howl == null) {
            return false;
        }
        return canHear();
    }

    //  Domination

    /** A werewolf can try to dominate a target if the target is not too strong for it. */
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

    /** @return true if the domination succeeds, false if it is not possible or if the target resists */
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

    /** Loses one rank, but never goes down to omega (omega is declared, not reached). */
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

    //  Lien avec la meute

    /** Called by the pack when it adds this werewolf. */
    public void joinPack(Pack pack) {
        this.pack = pack;
    }

    /** Asks the pack to remove this werewolf (the pack then calls clearPack). */
    public void leavePack() {
        if (pack != null) {
            pack.removeMember(this);
        }
    }

    /** Called by the pack when it removes this werewolf: back to solitary life. */
    public void clearPack() {
        pack = null;
        rank = NO_RANK;
    }

    public void resetDominations() {
        dominationsExercised = 0;
        dominationsSuffered = 0;
    }

    //  Transformation en humain

    /** Chance to leave the pack and the enclosure when turning human: the higher the level, the lower the chance. */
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

    /** @return true if the werewolf leaves its pack (and the enclosure) for good */
    public boolean goHuman(Random random) {
        // On tire un nombre entre 0 et 1 : s'il est sous la chance de partir, le loup part
        if (random.nextDouble() < getLeaveChance()) {
            leavePack();
            return true;
        }
        return false;
    }

    //  Vieillissement et affichage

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

    // Hérité du TD3 (interface FantasticBeing)

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    @Override
    public String makeASound() {
        return "AOUUUUUUU !!";
    }
}