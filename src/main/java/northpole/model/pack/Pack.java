package northpole.model.pack;

import northpole.model.character.Age;
import northpole.model.character.Sex;
import northpole.model.character.Werewolf;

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

    public static final String GREEK_RANKS = "αβγδεζηθικλμνξοπρστυφχψω";

    private static final char BETA = 'β';
    private static final char GAMMA = 'γ';
    // A new rank is opened when a wolf is 10 points weaker than the leader of the current rank
    private static final int RANK_STRENGTH_GAP = 10;
    // ψ is the last rank we can give: ω is only given by declareOmega
    private static final int LAST_NORMAL_RANK = GREEK_RANKS.length() - 2;
    // Under this domination factor, a wolf loses one rank
    private static final int DOMINATION_THRESHOLD = -2;

    private final String location;
    private final List<Werewolf> members = new ArrayList<>();
    private Couple alphaCouple;

    public Pack(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Le lieu ne peut pas être nul ou vide.");
        }
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    public List<Werewolf> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public Couple getLeadingCouple() {
        return alphaCouple;
    }

    public Werewolf getAlphaMale() {
        if (alphaCouple == null) {
            return null;
        }
        return alphaCouple.getMale();
    }

    public Werewolf getAlphaFemale() {
        if (alphaCouple == null) {
            return null;
        }
        return alphaCouple.getFemale();
    }

    /** Gives a rank to a member. */
    public void setRank(Werewolf wolf, char rank) {
        if (wolf == null || !members.contains(wolf)) {
            throw new IllegalArgumentException("Le loup n'est pas membre de cette meute.");
        }
        if (GREEK_RANKS.indexOf(rank) < 0) {
            throw new IllegalArgumentException("Rang inconnu : " + rank);
        }
        wolf.setRank(rank);
    }

    /** Makes an adult member an omega. */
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

    /** Removes a wolf. If it was in the alpha couple, the pack has no couple anymore. */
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
     * Builds the hierarchy of a new pack from lone wolves:
     * the strongest adult male and adult female form the alpha couple,
     * weak adults become omega, the others get a rank according to their strength.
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

        // Strongest wolves first
        List<Werewolf> sorted = new ArrayList<>(wolves);
        sortByStrength(sorted);

        // The first adult male and the first adult female of the list are the strongest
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
        // The partner is chosen first, because the level depends on the rank
        Werewolf newAlphaFemale = findBestAdultFemale();
        if (newAlphaFemale == null) {
            throw new IllegalStateException("Aucune femelle adulte dans la meute.");
        }

        Werewolf formerMale = getAlphaMale();
        Werewolf formerFemale = getAlphaFemale();
        if (formerMale != null) {
            if (formerMale.isAlpha()) {
                // The domination did not swap the ranks yet: the former alpha male takes the challenger's rank
                setRank(formerMale, getRankToGive(newAlphaMale));
            }
            // The former alpha female takes the rank of her former partner
            setRank(formerFemale, formerMale.getRank());
        }

        // A wolf still α here has lost her partner: she goes down to β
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

    /** The alpha couple has babies: they are γ, or β if nobody in the pack is β yet. */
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

    private boolean hasRank(char rank) {
        for (Werewolf wolf : members) {
            if (wolf.getRank() == rank) {
                return true;
            }
        }
        return false;
    }

    /** Wolves with a low domination factor lose one rank (not the alphas, not the omegas). */
    public void decreaseRanks() {
        for (Werewolf wolf : members) {
            if (canLoseRank(wolf)) {
                wolf.lowerRank();
            }
        }
    }

    private boolean canLoseRank(Werewolf wolf) {
        if (wolf.getDominationFactor() >= DOMINATION_THRESHOLD) {
            return false;
        }
        if (wolf.isAlpha() || wolf.isOmega()) {
            return false;
        }
        // The last wolf of its sex at this rank must not leave it
        return countSameRankAndSex(wolf) > 1;
    }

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

    /** The ranking of the pack: one block per occupied rank, from α to ω. */
    public String ranking() {
        String result = "";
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

    /** The characteristics of every member, one wolf per line. */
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
        return "Meute [lieu : " + location + ", effectif : " + members.size() + ", couple α : " + couple + "]";
    }
}