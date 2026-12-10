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

    /** Smallest number of babies in a litter. */
    public static final int MIN_BABIES = 1;

    /** Biggest number of babies in a litter. */
    public static final int MAX_BABIES = 7;

    // Caractéristiques d'un bébé : 1 an, force entre 10 et 30
    private static final int BABY_AGE = 1;
    private static final int BABY_MIN_STRENGTH = 10;
    private static final int BABY_STRENGTH_RANGE = 21;

    // Partagé par tous les couples, pour que chaque bébé ait un nom unique
    private static int numberOfBabiesBorn;

    private final Werewolf male;
    private final Werewolf female;

    /**
     * Creates a couple.
     *
     * @param male   the male partner
     * @param female the female partner
     * @throws IllegalArgumentException if one partner is null or does not have the right sex
     */
    public Couple(Werewolf male, Werewolf female) {
        // Un couple, c'est forcément un mâle et une femelle
        if (male == null || female == null || male.getSex() != Sex.MALE || female.getSex() != Sex.FEMALE) {
            throw new IllegalArgumentException("A couple needs a male and a female.");
        }
        this.male = male;
        this.female = female;
    }

    /**
     * Returns the male partner.
     *
     * @return the male
     */
    public Werewolf getMale() {
        return male;
    }

    /**
     * Returns the female partner.
     *
     * @return the female
     */
    public Werewolf getFemale() {
        return female;
    }

    /**
     * Tells if a werewolf is one of the two partners.
     *
     * @param werewolf the werewolf to check
     * @return true if it is the male or the female of the couple
     */
    public boolean includes(Werewolf werewolf) {
        return werewolf == male || werewolf == female;
    }

    /**
     * Returns a short text with the names of the two partners.
     *
     * @return the text, for example "Couple α : Rex et Luna"
     */
    public String getSummary() {
        return "Couple α : " + male.getName() + " et " + female.getName();
    }

    /**
     * The couple has between 1 and 7 baby werewolves.
     *
     * @param random the source of randomness
     * @return the new babies (they are not in a pack yet)
     */
    public List<Werewolf> haveBabies(Random random) {
        // Nombre de bébés au hasard, de 1 à 7
        int numberOfBabies = MIN_BABIES + random.nextInt(MAX_BABIES - MIN_BABIES + 1);
        List<Werewolf> babies = new ArrayList<>();
        for (int i = 0; i < numberOfBabies; i++) {
            // Nom unique : "Bebe A", "Bebe B", ...
            numberOfBabiesBorn++;
            String name = "Bebe " + numberToLetters(numberOfBabiesBorn);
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

    /**
     * Changes a number into letters: 1 gives "A", 2 gives "B", 26 gives "Z", 27 gives "AA".
     * The names of the characters cannot contain digits, so we use letters.
     */

    // Pourquoi des lettres, et pas un simple compteur de lettres
    // - Le nom d'un personnage refuse les chiffres : pas de "Bebe 1".
    // - Il n'y a que 26 lettres. Après "Bebe Z", un compteur de lettres sortirait de
    //   l'alphabet (nom refusé) ou repasserait par A (nom déjà pris, donc erreur).
    // - Le compteur est static : il continue de monter pendant tous les tests de Maven.
    // On compte donc comme les colonnes d'un tableur : A à Z, puis AA, AB, AC...

    private static String numberToLetters(int number) {
        String letters = "";
        while (number > 0) {
            // On compte à partir de 0 : 0 donne A, 1 donne B, ...
            number = number - 1;
            char letter = (char) ('A' + number % 26);
            // On ajoute la nouvelle lettre devant, puis on passe au chiffre suivant
            letters = letter + letters;
            number = number / 26;
        }
        return letters;
    }
}