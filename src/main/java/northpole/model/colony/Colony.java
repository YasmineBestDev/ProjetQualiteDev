package northpole.model.colony;

import northpole.model.building.Enclosure;
import northpole.model.character.Age;
import northpole.model.character.GameCharacter;
import northpole.model.character.Sex;
import northpole.model.character.Werewolf;
import northpole.model.exceptions.BuildingIsFullException;
import northpole.model.exceptions.CharacterAlreadyExistsException;
import northpole.model.exceptions.CharacterNotAllowedException;
import northpole.model.howl.Howl;
import northpole.model.howl.HowlExchange;
import northpole.model.howl.HowlType;
import northpole.model.pack.Pack;
import northpole.model.colors.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * A colony: all the packs living in the same enclosure, and the time loop of their life.
 *
 * @author Adam Mankai
 */
public class Colony implements Iterable<Pack> {

    // Une année dure 10 tours, la saison des amours dure les 3 premiers
    /**
     * Number of turns in a year.
     */
    public static final int YEAR_LENGTH = 10;
    /**
     * Number of turns of the breeding season, at the start of each year.
     */
    public static final int SEASON_LENGTH = 3;

    // Chances (entre 0 et 1) que chaque événement arrive à un tour
    /**
     * Chance that a pack has babies, each turn of the breeding season.
     */
    public static final double BIRTH_CHANCE = 0.25;
    /**
     * Chance that a werewolf gets older, each turn.
     */
    public static final double AGING_CHANCE = 0.05;
    /**
     * Chance that a werewolf howls in the colony, each turn.
     */
    public static final double HOWL_CHANCE = 0.4;
    /**
     * Chance that a werewolf turns human, each turn.
     */
    public static final double TRANSFORM_CHANCE = 0.02;
    /**
     * Chance that a challenger beaten by the alpha male leaves the pack.
     */
    public static final double CHALLENGER_LEAVE_CHANCE = 0.3;
    /**
     * Chance that an omega leaves its pack, each turn.
     */
    public static final double OMEGA_LEAVE_CHANCE = 0.1;
    /**
     * Chance that a spontaneous howl is a pack howl (if not, it is a domination howl).
     */
    public static final double PACK_HOWL_CHANCE = 0.5;
    private static final String PACK_LOCATION = "l'enclos";

    public static final int MAX_PACK_SIZE = 12;

    /**
     * Magie de Noël d'un nouveau-né : 0, pour qu'une portée ne fasse pas gagner la partie.
     */
    public static final int BABY_MAGIC = 0;
    private final Enclosure enclosure;
    private final List<Pack> packs = new ArrayList<>();
    private final HowlExchange howlExchange = new HowlExchange();
    private int turn;

    /**
     * Creates a colony that lives in an enclosure.
     *
     * @param enclosure the enclosure where the werewolves live
     */
    public Colony(Enclosure enclosure) {
        this.enclosure = enclosure;
    }

    /**
     * Adds a pack to the colony, if it is not already there.
     *
     * @param pack the pack to add
     * @throws IllegalArgumentException if the pack is null
     */
    public void addPack(Pack pack) {
        if (pack == null) {
            throw new IllegalArgumentException("A colony cannot contain a null pack.");
        }
        if (!packs.contains(pack)) {
            packs.add(pack);
        }
    }

    /**
     * {@return the packs of the colony}
     */
    public List<Pack> getPacks() {
        return packs;
    }

    /**
     * Lets us write: for (Pack pack : colony).
     */
    @Override
    public Iterator<Pack> iterator() {
        return packs.iterator();
    }

    /**
     * True during the first turns of each year.
     */
    public boolean isBreedingSeason() {
        return turn % YEAR_LENGTH < SEASON_LENGTH;
    }

    /**
     * All the werewolves of the enclosure, in a pack or not.
     */
    public List<Werewolf> getWerewolves() {
        List<Werewolf> werewolves = new ArrayList<>();
        for (GameCharacter character : enclosure.getCharacters()) {
            // On ne garde que les personnages qui sont des loups-garous
            if (character instanceof Werewolf werewolf) {
                werewolves.add(werewolf);
            }
        }
        return werewolves;
    }

    /**
     * The werewolves that have no pack.
     */
    public List<Werewolf> getSolitaries() {
        List<Werewolf> solitaries = new ArrayList<>();
        for (Werewolf werewolf : getWerewolves()) {
            if (werewolf.isLone()) {
                solitaries.add(werewolf);
            }
        }
        return solitaries;
    }

    /**
     * Displays every pack with its ranking, then the solitary werewolves.
     */
    public String getSummary() {
        String summary = "";
        for (Pack pack : packs) {
            summary = summary + pack + "\n" + pack.ranking();
        }
        for (Werewolf solitary : getSolitaries()) {
            summary = summary + "Solitaire : " + solitary.getSummary() + "\n";
        }
        return summary;
    }


    // Un tour de la colonie : les 6 actions


    /**
     * Runs one turn of the colony: the 6 actions, then the cleaning of the packs.
     *
     * @param random the source of randomness
     */
    public void passTime(Random random) {
        turn = turn + 1;

        foundNewPack();                      // action 1 : fonder une meute
        if (isBreedingSeason()) {
            breed(random);                   // action 2 : naissances
        }
        evolveHierarchies(random);           // action 3 : évolution de la hiérarchie
        ageWerewolves(random);               // action 4 : vieillissement
        exchangeHowls(random);               // action 5 : hurlements
        transformWerewolves(random);         // action 6 : transformation en humain

        repairAlphaCouples();                // si un couple α a perdu un partenaire
        removeEmptyPacks();                  // on supprime les meutes vides
    }

    // ---------- Action 1 : fonder une meute ----------

    void foundNewPack() {
        // Une seule meute à un endroit donné
        if (!packs.isEmpty()) {
            return;
        }
        List<Werewolf> solitaries = getSolitaries();
        // Il faut un mâle adulte ET une femelle adulte parmi les solitaires
        if (!hasAdult(solitaries, Sex.MALE)) {
            return;
        }
        if (!hasAdult(solitaries, Sex.FEMALE)) {
            return;
        }
        Pack pack = new Pack(PACK_LOCATION);
        pack.buildHierarchy(solitaries);
        packs.add(pack);
        System.out.println(Colors.YELLOW + "Une nouvelle meute se forme : " + Colors.RESET + pack);
    }

    /**
     * True if the list contains at least one adult of this sex.
     */
    private boolean hasAdult(List<Werewolf> werewolves, Sex sex) {
        for (Werewolf werewolf : werewolves) {
            if (werewolf.getAgeCategory() == Age.ADULT && werewolf.getSex() == sex) {
                return true;
            }
        }
        return false;
    }

    // ---------- Action 2 : naissances ----------

    void breed(Random random) {
        for (Pack pack : packs) {
            boolean packNotFull = pack.getMembers().size() < MAX_PACK_SIZE;
            if (packNotFull && random.nextDouble() < BIRTH_CHANCE) {
                bringBabiesIntoEnclosure(pack, random);
            }
        }
    }

    private void bringBabiesIntoEnclosure(Pack pack, Random random) {
        int born = 0;
        // reproduce() crée les bébés et les met dans la meute
        for (Werewolf baby : pack.reproduce(random)) {
            // Un nouveau-né a peu de magie de Noël
            baby.setChristmasMagicMetric(BABY_MAGIC);
            try {
                // Il faut aussi les mettre dans l'enclos
                enclosure.welcomeCharacter(baby);
                born = born + 1;
            } catch (BuildingIsFullException | CharacterNotAllowedException | CharacterAlreadyExistsException e) {
                // L'enclos refuse ce bébé : on le retire de la meute
                pack.removeMember(baby);
            }
        }
        if (born > 0) {
            System.out.println(Colors.YELLOW + born + " bébé(s) naissent dans la meute de " + pack.getLocation() + Colors.RESET);
        }
    }

    //  Action 3 : évolution de la hiérarchie

    void evolveHierarchies(Random random) {
        // Copie de la liste : une meute pourrait être modifiée pendant la boucle
        for (Pack pack : new ArrayList<>(packs)) {
            evolveHierarchy(pack, random);
        }
    }

    private void evolveHierarchy(Pack pack, Random random) {
        List<Werewolf> members = new ArrayList<>(pack.getMembers());
        if (members.size() < 2) {
            return;
        }
        // On tire deux loups au hasard : un agresseur et une cible
        Werewolf aggressor = pickOne(members, random);
        Werewolf target = pickOne(members, random);

        tryToDominate(pack, aggressor, target, random);
        pack.decreaseRanks();
        makeOmegasLeave(pack, random);
    }

    private void tryToDominate(Pack pack, Werewolf aggressor, Werewolf target, Random random) {
        // Seul un adulte attaque
        if (aggressor.getAgeCategory() != Age.ADULT) {
            return;
        }
        //  pas soi-même, pas la femelle α, pas une cible trop forte
        if (!aggressor.canTryToDominate(target)) {
            return;
        }
        // Un loup ne s'attaque qu'à un loup de rang plus haut que le sien.
        // En grec, α < β < γ ... < ω : la lettre la plus petite est le rang le plus haut.
        // Même rang ou rang plus bas : on ne change rien.
        if (aggressor.getRank() <= target.getRank()) {
            return;
        }
        // Seul un mâle peut attaquer le mâle α
        boolean targetIsAlphaMale = target == pack.getAlphaMale();
        if (targetIsAlphaMale && aggressor.getSex() != Sex.MALE) {
            return;
        }

        if (aggressor.dominate(target)) {
            aggressorWins(pack, aggressor, target, targetIsAlphaMale);
        } else {
            aggressorLoses(pack, aggressor, target, targetIsAlphaMale, random);
        }
    }

    private void aggressorWins(Pack pack, Werewolf aggressor, Werewolf target, boolean targetWasAlphaMale) {
        System.out.println(Colors.YELLOW + aggressor.getName() + " domine " + target.getName() + Colors.RESET);
        if (!targetWasAlphaMale) {
            return;
        }
        if (!hasAdult(pack.getMembers(), Sex.FEMALE)) {
            return;
        }
        // Le mâle α a été battu donc l'agresseur devient le nouveau mâle α
        pack.formCouple(aggressor);
        System.out.println(Colors.YELLOW + "Nouveau " + pack.getLeadingCouple().getSummary() + Colors.RESET);
    }

    private void aggressorLoses(Pack pack, Werewolf aggressor, Werewolf target,
                                boolean targetWasAlphaMale, Random random) {
        System.out.println(target.getName() + " repousse " + aggressor.getName());
        if (!targetWasAlphaMale) {
            return;
        }
        // Un challenger battu par le mâle α peut quitter la meute
        if (random.nextDouble() < CHALLENGER_LEAVE_CHANCE) {
            System.out.println(Colors.YELLOW + aggressor.getName() + " quitte la meute et devient solitaire" + Colors.RESET);
            pack.removeMember(aggressor);
        }
    }

    private void makeOmegasLeave(Pack pack, Random random) {
        for (Werewolf member : new ArrayList<>(pack.getMembers())) {
            if (member.isOmega()) {
                if (random.nextDouble() < OMEGA_LEAVE_CHANCE) {
                    System.out.println(Colors.YELLOW + member.getName() + " (ω) quitte la meute et devient solitaire" + Colors.RESET);
                    pack.removeMember(member);
                }
            }
        }
    }

    //  Action 4 : vieillissement

    void ageWerewolves(Random random) {
        for (Werewolf werewolf : getWerewolves()) {
            if (random.nextDouble() < AGING_CHANCE) {
                werewolf.grow();
                System.out.println(Colors.YELLOW + werewolf.getName() + " vieillit" + Colors.RESET);
            }
        }
    }

    // ---------- Action 5 : hurlements ----------

    void exchangeHowls(Random random) {
        List<Werewolf> howlers = getHowlers();
        if (howlers.isEmpty()) {
            return;
        }
        if (random.nextDouble() >= HOWL_CHANCE) {
            return;
        }
        // Un loup au hasard hurle, avec un type de hurlement au hasard
        Werewolf emitter = pickOne(howlers, random);
        Howl howl = emitter.howl(chooseHowlType(random));

        System.out.println(howl.getSummary());
        for (Howl answer : emitHowl(howl, random)) {
            System.out.println("   réponse : " + answer.getSummary());
        }
    }

    /**
     * The werewolves that are able to howl (not resting).
     */
    private List<Werewolf> getHowlers() {
        List<Werewolf> howlers = new ArrayList<>();
        for (Werewolf werewolf : getWerewolves()) {
            if (werewolf.canHowl()) {
                howlers.add(werewolf);
            }
        }
        return howlers;
    }

    /**
     * A spontaneous howl is a pack howl or a domination howl: the other types are only answers.
     */
    private HowlType chooseHowlType(Random random) {
        // La soumission et l'agressivité n'existent que comme réponses à une domination
        if (random.nextDouble() < PACK_HOWL_CHANCE) {
            return HowlType.PACK;
        }
        return HowlType.DOMINATION;
    }

    /**
     * The answers to a howl: first from the pack of the emitter, then from the other packs.
     */
    public List<Howl> emitHowl(Howl howl, Random random) {
        Pack emitterPack = howl.getEmitter().getPack();
        List<Howl> answers = new ArrayList<>();

        // Réponses de la meute de celui qui hurle
        if (emitterPack != null) {
            answers.addAll(howlExchange.packAnswers(howl, emitterPack.getMembers(), random));
        }
        // Réponses éventuelles des autres meutes
        List<Werewolf> outsiders = new ArrayList<>();
        for (Pack pack : packs) {
            if (pack != emitterPack) {
                outsiders.addAll(pack.getMembers());
            }
        }
        answers.addAll(howlExchange.outsideAnswers(howl, outsiders, random));
        return answers;
    }

    // ---------- Action 6 : transformation en humain ----------

    void transformWerewolves(Random random) {
        for (Werewolf werewolf : getWerewolves()) {
            if (random.nextDouble() < TRANSFORM_CHANCE) {
                transform(werewolf, random);
            }
        }
    }

    private void transform(Werewolf werewolf, Random random) {
        // goHuman() décide si le loup part pour de bon, selon son niveau
        if (werewolf.goHuman(random)) {
            enclosure.removeCharacter(werewolf);
            System.out.println(Colors.YELLOW + werewolf.getName() + " se transforme en humain et quitte l'enclos" + Colors.RESET);
        } else {
            System.out.println(Colors.YELLOW + werewolf.getName() + " se transforme en humain mais reste parmi les siens" + Colors.RESET);
        }
    }

    // Entretien des meutes

    /**
     * If a pack lost a partner of its alpha couple, a new couple is formed.
     */
    private void repairAlphaCouples() {
        for (Pack pack : packs) {
            repairAlphaCouple(pack);
        }
    }

    private void repairAlphaCouple(Pack pack) {
        // Il y a déjà un couple α : rien à réparer
        if (pack.getLeadingCouple() != null) {
            return;
        }
        // Le nouveau mâle α sera le mâle adulte le plus fort
        Werewolf strongestMale = findStrongestAdultMale(pack);
        // Sans mâle adulte ou sans femelle adulte, on ne peut pas faire de couple
        if (strongestMale == null) {
            return;
        }
        if (!hasAdult(pack.getMembers(), Sex.FEMALE)) {
            return;
        }
        // formCouple choisit lui-même la meilleure femelle adulte
        pack.formCouple(strongestMale);
        System.out.println(Colors.YELLOW + "Nouveau " + pack.getLeadingCouple().getSummary() + Colors.RESET);
    }

    private Werewolf findStrongestAdultMale(Pack pack) {
        // best garde le plus fort trouvé jusqu'ici
        Werewolf best = null;
        for (Werewolf member : pack.getMembers()) {
            // On ne regarde que les mâles adultes
            if (member.getSex() == Sex.MALE && member.getAgeCategory() == Age.ADULT) {
                // Le premier trouvé, ou un plus fort que best, devient le nouveau best
                if (best == null || member.getStrength() > best.getStrength()) {
                    best = member;
                }
            }
        }
        return best;
    }

    private void removeEmptyPacks() {
        // On ne peut pas supprimer pendant la boucle : on note d'abord les meutes vides
        List<Pack> emptyPacks = new ArrayList<>();
        for (Pack pack : packs) {
            if (pack.getMembers().isEmpty()) {
                emptyPacks.add(pack);
            }
        }
        // Puis on les supprime toutes d'un coup
        packs.removeAll(emptyPacks);
    }

    /**
     * Picks one element at random in a list: it works for a list of any type.
     */
    private static <T> T pickOne(List<T> elements, Random random) {
        // nextInt(taille) donne une place entre 0 et taille - 1
        return elements.get(random.nextInt(elements.size()));
    }
}