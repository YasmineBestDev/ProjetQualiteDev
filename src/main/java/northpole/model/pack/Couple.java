package northpole.model.pack;

import northpole.model.character.Sex;
import northpole.model.character.Werewolf;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The alpha couple of a pack: the only legitimate couple, allowed to have babies.
 *
 * @author Adam Mankai
 */
public class Couple {

    // Une portée compte de 1 à 7 bébés (règle du sujet)
    public static final int MIN_BABIES = 1;
    public static final int MAX_BABIES = 7;

    // Caractéristiques d'un bébé : 1 an, force entre 10 et 30
    private static final int BABY_AGE = 1;
    private static final int BABY_MIN_STRENGTH = 10;
    private static final int BABY_STRENGTH_RANGE = 21;

    // Partagé par tous les couples, pour que chaque bébé ait un nom unique
    private static int numberOfBabiesBorn;

    private final Werewolf male;
    private final Werewolf female;

    public Couple(Werewolf male, Werewolf female) {
        // Un couple, c'est forcément un mâle et une femelle
        if (male == null || female == null || male.getSex() != Sex.MALE || female.getSex() != Sex.FEMALE) {
            throw new IllegalArgumentException("A couple needs a male and a female.");
        }
        this.male = male;
        this.female = female;
    }

    public Werewolf getMale() {
        return male;
    }

    public Werewolf getFemale() {
        return female;
    }

    /** True if this werewolf is one of the two partners. */
    public boolean includes(Werewolf werewolf) {
        return werewolf == male || werewolf == female;
    }

    public String getSummary() {
        return "Couple α : " + male.getName() + " et " + female.getName();
    }

    /** The couple has between 1 and 7 baby werewolves. */
    public List<Werewolf> haveBabies(Random random) {
        // Nombre de bébés au hasard, de 1 à 7
        int numberOfBabies = MIN_BABIES + random.nextInt(MAX_BABIES - MIN_BABIES + 1);
        List<Werewolf> babies = new ArrayList<>();
        for (int i = 0; i < numberOfBabies; i++) {
            // Nom unique : "Bebe A", "Bebe B", ...
            numberOfBabiesBorn++;
            StringBuilder suffix = new StringBuilder();
            int n = numberOfBabiesBorn;
            while (n > 0) {
                n--;
                suffix.insert(0, (char) ('A' + n % 26));
                n = n / 26;
            }
            String name = "Bebe " + suffix;
            // Sexe tiré à pile ou face
            char gender = 'F';
            if (random.nextBoolean()) {
                gender = 'M';
            }
            int strength = BABY_MIN_STRENGTH + random.nextInt(BABY_STRENGTH_RANGE);
            babies.add(new Werewolf(name, gender, BABY_AGE, strength, Werewolf.DEFAULT_IMPULSIVENESS));
        }
        return babies;
    }
}

