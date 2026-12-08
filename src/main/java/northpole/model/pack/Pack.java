package northpole.model.pack;

import northpole.model.character.Age;
import northpole.model.character.Sex;
import northpole.model.character.Werewolf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/**
 * A pack of werewolves living at a location and led by an alpha couple.
 */
public final class Pack {
    private static final String GREEK_RANKS = "αβγδεζηθικλμνξοπρστυφχψω";

    private final String location;
    private final List<Werewolf> members = new ArrayList<>();
    private Couple alphaCouple;

    private static final int RANK_STRENGTH_GAP = 10;
    private static final int LAST_REGULAR_RANK = GREEK_RANKS.length() - 2;

    public Pack(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Le lieu ne peut pas être nul ou vide.");
        }
        this.location = location;
    }

    public Colony getColony() {
        if (members.isEmpty()) {
            return null;
        }
        return members.get(0).getColony();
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
        return (alphaCouple != null) ? alphaCouple.getMale() : null;
    }

    public Werewolf getAlphaFemale() {
        return (alphaCouple != null) ? alphaCouple.getFemale() : null;
    }

    public Character getRankOf(Werewolf w) {
        if (w == null || !members.contains(w)) {
            return null;
        }
        return w.getRank();
    }

    public void setRank(Werewolf w, char rank) {
        if (w == null || !members.contains(w)) {
            throw new IllegalArgumentException("Le loup n'est pas membre de cette meute.");
        }
        if (GREEK_RANKS.indexOf(rank) < 0) {
            throw new IllegalArgumentException("Rang inconnu : " + rank);
        }
        w.setRank(rank);
    }

    public void buildHierarchy(List<Werewolf> wolves) {
        List<Werewolf> sorted = new ArrayList<>(wolves);
        sorted.sort((w1, w2) -> Integer.compare(w2.getStrength(), w1.getStrength()));

        // In the sorted list, the first adult of each sex is the strongest
        Werewolf alphaMale = null;
        Werewolf alphaFemale = null;
        int totalStrength = 0;
        for (Werewolf w : sorted) {
            totalStrength += w.getStrength();
            if (w.getAge() == Age.ADULT) {
                if (alphaMale == null && w.getSex() == Sex.MALE) {
                    alphaMale = w;
                }
                if (alphaFemale == null && w.getSex() == Sex.FEMALE) {
                    alphaFemale = w;
                }
            }
        }
        if (alphaMale == null || alphaFemale == null) {
            throw new IllegalArgumentException("Une meute a besoin d'un mâle adulte et d'une femelle adulte.");
        }
        this.alphaCouple = new Couple(alphaMale, alphaFemale);

        double averageStrength = (double) totalStrength / sorted.size();
        int rankIndex = 0;           // 0: no ordinary rank opened yet
        int rankTopStrength = 0;
        for (Werewolf w : sorted) {
            addMember(w);
            if (w == alphaMale || w == alphaFemale) {
                setRank(w, GREEK_RANKS.charAt(0));
            } else if (w.getAge() == Age.ADULT && w.getStrength() < averageStrength) {
                declareOmega(w);
            } else {
                if (rankIndex == 0 || rankTopStrength - w.getStrength() > RANK_STRENGTH_GAP) {
                    rankIndex = Math.min(rankIndex + 1, LAST_REGULAR_RANK);
                    rankTopStrength = w.getStrength();
                }
                setRank(w, GREEK_RANKS.charAt(rankIndex));
            }
        }

        public void addMember(Werewolf w) {
            if (w == null) {
                throw new IllegalArgumentException("Le loup ne peut pas être nul.");
            }
            if (members.contains(w)) {
                throw new IllegalArgumentException("Ce loup est déjà membre de cette meute.");
            }
            if (!w.isLone()) {
                throw new IllegalArgumentException("Ce loup appartient déjà à une autre meute.");
            }
            members.add(w);
            w.joinPack(this);
        }

        public void removeMember(Werewolf w) {
            if (w != null && members.remove(w)) {
                w.leavePack();
                if (alphaCouple != null && (w.equals(getAlphaMale()) || w.equals(getAlphaFemale()))) {
                    alphaCouple = null;
                }
            }
        }
}