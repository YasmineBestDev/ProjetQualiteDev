package northpole.model.pack;

import northpole.model.character.Age;
import northpole.model.character.Sex;
import northpole.model.character.Werewolf;
import northpole.model.colors.Colors;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * A pack of werewolves living at a location and led by an alpha couple.
 *
 * @author Gabriel Gouin, Adam Mankai
 */
public final class Pack {

    /** The ranks, from the highest (α) to the lowest (ω). */
    public static final String GREEK_RANKS = "αβγδεζηθικλμνξοπρστυφχψω";

    private static final char BETA = 'β';
    private static final char GAMMA = 'γ';
    // On ouvre un nouveau rang quand un loup a 10 points de moins que le chef du rang actuel
    private static final int RANK_STRENGTH_GAP = 10;
    // ψ est le dernier rang qu'on peut donner : ω ne se donne qu'avec declareOmega
    private static final int LAST_NORMAL_RANK = GREEK_RANKS.length() - 2;
    // Sous ce facteur de domination, un loup perd un rang
    private static final int DOMINATION_THRESHOLD = -2;

    private final String location;
    private final List<Werewolf> members = new ArrayList<>();
    private Couple alphaCouple;

    /**
     * Creates an empty pack.
     *
     * @param location the place where the pack lives
     * @throws IllegalArgumentException if the location is null or empty
     */
    public Pack(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Le lieu ne peut pas être nul ou vide.");
        }
        this.location = location;
    }

    /**
     * Returns the place where the pack lives.
     *
     * @return the location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns the members of the pack. The list cannot be changed.
     *
     * @return the members
     */
    public List<Werewolf> getMembers() {
        return Collections.unmodifiableList(members);
    }

    /**
     * Returns the alpha couple of the pack.
     *
     * @return the couple, or null if the pack has no couple
     */
    public Couple getLeadingCouple() {
        return alphaCouple;
    }

    /**
     * Returns the alpha male of the pack.
     *
     * @return the alpha male, or null if the pack has no couple
     */
    public Werewolf getAlphaMale() {
        if (alphaCouple == null) {
            return null;
        }
        return alphaCouple.getMale();
    }

    /**
     * Returns the alpha female of the pack.
     *
     * @return the alpha female, or null if the pack has no couple
     */
    public Werewolf getAlphaFemale() {
        if (alphaCouple == null) {
            return null;
        }
        return alphaCouple.getFemale();
    }

    /**
     * Gives a rank to a member of the pack.
     *
     * @param wolf the member
     * @param rank a letter of {@link #GREEK_RANKS}
     * @throws IllegalArgumentException if the wolf is not a member or the rank is unknown
     */
    public void setRank(Werewolf wolf, char rank) {
        if (wolf == null || !members.contains(wolf)) {
            throw new IllegalArgumentException("Le loup n'est pas membre de cette meute.");
        }
        if (GREEK_RANKS.indexOf(rank) < 0) {
            throw new IllegalArgumentException("Rang inconnu : " + rank);
        }
        wolf.setRank(rank);
    }

    /**
     * Makes an adult member an omega.
     *
     * @param wolf the member
     * @throws IllegalArgumentException if the wolf is not a member, is an alpha or is not an adult
     */
    public void declareOmega(Werewolf wolf) {
        if (wolf == null || !members.contains(wolf)) {
            throw new IllegalArgumentException("Le loup n'est pas membre de cette meute.");
        }
        if (wolf == getAlphaMale() || wolf == getAlphaFemale()) {
            throw new IllegalArgumentException("Un loup α ne peut pas devenir ω.");
        }
        if (wolf.getAgeCategory() != Age.ADULT) {
            throw new IllegalArgumentException("Seul un adulte peut être ω.");
        }
        setRank(wolf, Werewolf.OMEGA);
    }

    /**
     * Adds a lone werewolf to the pack.
     *
     * @param wolf the werewolf to add
     * @throws IllegalArgumentException if the wolf is null, already in this pack or in another pack
     */
    public void addMember(Werewolf wolf) {
        if (wolf == null) {
            throw new IllegalArgumentException("Le loup ne peut pas être nul.");
        }
        if (members.contains(wolf)) {
            throw new IllegalArgumentException("Ce loup est déjà membre de cette meute.");
        }
        if (!wolf.isLone()) {
            throw new IllegalArgumentException("Ce loup appartient déjà à une autre meute.");
        }
        members.add(wolf);
        wolf.joinPack(this);
    }

    /**
     * Removes a werewolf from the pack. If it was in the alpha couple, the pack has no couple anymore.
     *
     * @param wolf the member to remove
     * @throws IllegalArgumentException if the wolf is not a member
     */
    public void removeMember(Werewolf wolf) {
        if (wolf == null || !members.remove(wolf)) {
            throw new IllegalArgumentException("Le loup n'est pas membre de cette meute.");
        }
        wolf.clearPack();
        if (wolf == getAlphaMale() || wolf == getAlphaFemale()) {
            alphaCouple = null;
        }
    }

    /**
     * Builds the hierarchy of a new pack from lone werewolves.
     * The strongest adult male and adult female form the alpha couple,
     * the weak adults become omega, the others get a rank according to their strength.
     *
     * @param wolves the lone werewolves that form the pack
     * @throws IllegalArgumentException if the list is empty, has a bad werewolf or has no adult male and female
     * @throws IllegalStateException    if the pack already has members
     */
    public void buildHierarchy(List<Werewolf> wolves) {
        if (wolves == null || wolves.isEmpty()) {
            throw new IllegalArgumentException("Une meute a besoin de loups pour construire sa hiérarchie.");
        }
        if (!members.isEmpty()) {
            throw new IllegalStateException("La hiérarchie ne se construit que pour une meute vide.");
        }
        for (Werewolf wolf : wolves) {
            if (wolf == null || !wolf.isLone()) {
                throw new IllegalArgumentException("Le groupe contient un loup nul ou déjà dans une meute.");
            }
            if (wolves.indexOf(wolf) != wolves.lastIndexOf(wolf)) {
                throw new IllegalArgumentException("Le groupe contient un loup en double.");
            }
        }

        // On trie les loups du plus fort au plus faible
        List<Werewolf> sorted = new ArrayList<>(wolves);
        sortByStrength(sorted);

        // Le premier mâle adulte et la première femelle adulte de la liste sont les plus forts
        Werewolf alphaMale = null;
        Werewolf alphaFemale = null;
        int totalStrength = 0;
        for (Werewolf wolf : sorted) {
            totalStrength = totalStrength + wolf.getStrength();
            if (wolf.getAgeCategory() == Age.ADULT) {
                if (alphaMale == null && wolf.getSex() == Sex.MALE) {
                    alphaMale = wolf;
                }
                if (alphaFemale == null && wolf.getSex() == Sex.FEMALE) {
                    alphaFemale = wolf;
                }
            }
        }
        if (alphaMale == null || alphaFemale == null) {
            throw new IllegalArgumentException("Une meute a besoin d'un mâle adulte et d'une femelle adulte.");
        }
        Couple newCouple = new Couple(alphaMale, alphaFemale);

        // On donne un rang à chaque loup, du plus fort au plus faible
        double averageStrength = (double) totalStrength / sorted.size();
        int rankIndex = 0;
        int leaderStrength = 0;
        for (Werewolf wolf : sorted) {
            addMember(wolf);
            if (wolf == alphaMale || wolf == alphaFemale) {
                setRank(wolf, Werewolf.ALPHA);
            } else if (isWeakAdult(wolf, averageStrength)) {
                declareOmega(wolf);
            } else {
                boolean noRankYet = rankIndex == 0;
                boolean muchWeaker = leaderStrength - wolf.getStrength() > RANK_STRENGTH_GAP;
                if (noRankYet || muchWeaker) {
                    rankIndex = rankIndex + 1;
                    if (rankIndex > LAST_NORMAL_RANK) {
                        rankIndex = LAST_NORMAL_RANK;
                    }
                    leaderStrength = wolf.getStrength();
                }
                setRank(wolf, GREEK_RANKS.charAt(rankIndex));
            }
        }
        alphaCouple = newCouple;
    }


    /**
     * Sorts the wolves from the strongest to the weakest (insertion sort).
     * The sort is stable: wolves with the same strength keep their order.
     */
    private static void sortByStrength(List<Werewolf> wolves) {
        for (int i = 1; i < wolves.size(); i++) {
            Werewolf current = wolves.get(i);
            int j = i - 1;
            while (j >= 0 && wolves.get(j).getStrength() < current.getStrength()) {
                wolves.set(j + 1, wolves.get(j));
                j = j - 1;
            }
            wolves.set(j + 1, current);
        }
    }

    /** An adult weaker than the average of the group becomes an omega. */
    private boolean isWeakAdult(Werewolf wolf, double averageStrength) {
        if (wolf.getAgeCategory() != Age.ADULT) {
            return false;
        }
        return wolf.getStrength() < averageStrength;
    }

    /**
     * Forms a new alpha couple around a male who has just beaten the alpha male.
     * His partner is the adult female with the highest level.
     * The former couple takes the rank the challenger had before.
     *
     * @param newAlphaMale the male who becomes the alpha male
     * @throws IllegalArgumentException if he is not a member, not an adult male, or already the alpha male
     * @throws IllegalStateException    if the pack has no adult female
     */
    public void formCouple(Werewolf newAlphaMale) {
        if (newAlphaMale == null || !members.contains(newAlphaMale)) {
            throw new IllegalArgumentException("Le loup n'est pas membre de cette meute.");
        }
        if (newAlphaMale.getSex() != Sex.MALE || newAlphaMale.getAgeCategory() != Age.ADULT) {
            throw new IllegalArgumentException("Le mâle α doit être un mâle adulte.");
        }
        if (newAlphaMale == getAlphaMale()) {
            throw new IllegalArgumentException("Ce loup est déjà le mâle α de la meute.");
        }
        // On choisit la partenaire en premier, car le niveau dépend du rang
        Werewolf newAlphaFemale = findBestAdultFemale();
        if (newAlphaFemale == null) {
            throw new IllegalStateException("Aucune femelle adulte dans la meute.");
        }

        Werewolf formerMale = getAlphaMale();
        Werewolf formerFemale = getAlphaFemale();
        if (formerMale != null) {
            if (formerMale.isAlpha()) {
                // La domination n'a pas encore échangé les rangs : l'ancien mâle α prend le rang du challenger
                setRank(formerMale, getRankToGive(newAlphaMale));
            }
            // L'ancienne femelle α prend le rang de son ancien partenaire
            setRank(formerFemale, formerMale.getRank());
        }

        // Un loup encore α ici a perdu son partenaire : il descend en β
        for (Werewolf wolf : members) {
            if (wolf.isAlpha()) {
                setRank(wolf, BETA);
            }
        }
        setRank(newAlphaMale, Werewolf.ALPHA);
        setRank(newAlphaFemale, Werewolf.ALPHA);
        alphaCouple = new Couple(newAlphaMale, newAlphaFemale);
    }

    /** The rank of the challenger, or β if it has no usable rank. */
    private char getRankToGive(Werewolf challenger) {
        if (GREEK_RANKS.indexOf(challenger.getRank()) <= 0) {
            return BETA;
        }
        return challenger.getRank();
    }

    /**
     * The alpha couple has babies: they are added to the pack with the rank γ,
     * or β if nobody in the pack is β yet.
     *
     * @param random the source of randomness
     * @return the new babies (an empty list if the pack has no couple)
     */
    public List<Werewolf> reproduce(Random random) {
        if (alphaCouple == null) {
            return Collections.emptyList();
        }
        char babyRank = BETA;
        if (hasRank(BETA)) {
            babyRank = GAMMA;
        }
        List<Werewolf> babies = alphaCouple.haveBabies(random);
        for (Werewolf baby : babies) {
            addMember(baby);
            setRank(baby, babyRank);
        }
        return babies;
    }

    /** True if at least one member has this rank. */
    private boolean hasRank(char rank) {
        for (Werewolf wolf : members) {
            if (wolf.getRank() == rank) {
                return true;
            }
        }
        return false;
    }

    /** Werewolves with a low domination factor lose one rank (not the alphas, not the omegas). */
    public void decreaseRanks() {
        for (Werewolf wolf : members) {
            if (canLoseRank(wolf)) {
                wolf.lowerRank();
            }
        }
    }

    /** True if the werewolf can lose one rank now. */
    private boolean canLoseRank(Werewolf wolf) {
        if (wolf.getDominationFactor() >= DOMINATION_THRESHOLD) {
            return false;
        }
        if (wolf.isAlpha() || wolf.isOmega()) {
            return false;
        }
        // Le dernier loup de son sexe à ce rang ne doit pas le quitter
        return countSameRankAndSex(wolf) > 1;
    }

    /** Counts the members with the same rank and the same sex as this werewolf (itself included). */
    private int countSameRankAndSex(Werewolf wolf) {
        int count = 0;
        for (Werewolf member : members) {
            if (member.getRank() == wolf.getRank() && member.getSex() == wolf.getSex()) {
                count = count + 1;
            }
        }
        return count;
    }

    /** The adult female of the pack with the highest level, or null if there is none. */
    private Werewolf findBestAdultFemale() {
        Werewolf best = null;
        for (Werewolf wolf : members) {
            if (wolf.getSex() == Sex.FEMALE && wolf.getAgeCategory() == Age.ADULT) {
                if (best == null || wolf.getLevel() > best.getLevel()) {
                    best = wolf;
                }
            }
        }
        return best;
    }

    /**
     * Returns the ranking of the pack: one block per rank that is used, from α to ω.
     *
     * @return the ranking as a text
     */
    public String ranking() {
        String result = "";
        // On parcourt les rangs dans l'ordre, de α à ω
        for (int i = 0; i < GREEK_RANKS.length(); i++) {
            char letter = GREEK_RANKS.charAt(i);
            String line = "";
            for (Werewolf member : members) {
                if (member.getRank() == letter) {
                    line = line + "  " + member + "\n";
                }
            }
            if (!line.isEmpty()) {
                result = result + letter + " :\n" + line;
            }
        }
        return result;
    }

    /**
     * Returns the characteristics of every member, one werewolf per line.
     *
     * @return the text with all the members
     */
    public String toStringMembers() {
        String result = "";
        for (Werewolf member : members) {
            result = result + member.getSummary() + "\n";
        }
        return result;
    }

    @Override
    public String toString() {
        String couple = "aucun";
        if (alphaCouple != null) {
            couple = alphaCouple.getSummary();
        }
        return Colors.PURPLE + "Meute [lieu : " + location + ", effectif : " + members.size() + ", couple α : " + couple + "]" + Colors.RESET;
    }
}