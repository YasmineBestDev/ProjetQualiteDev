package northpole.model.event;

import northpole.model.character.Creature;
import northpole.model.character.Humanoid;
import northpole.model.character.Werewolf;
import northpole.model.building.Building;
import northpole.model.character.GameCharacter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import northpole.model.colors.*;

/**
 * Funeral encounters, in which creatures devour humanoids.
 *
 * @author Adam Mankai
 */
public class FuneralEncounter {

    /**
     * Chance for a calm and silent humanoid to be devoured.
     */
    private static final double BASE_CHANCE = 0.05;

    /**
     * Chance for a noisy humanoid to be devoured.
     */
    private static final double NOISY_CHANCE = 0.2;

    /**
     * Chance for a resting humanoid to be devoured.
     */
    private static final double RESTING_CHANCE = 0.4;

    /**
     * Multiplier of the devour chance when the creature is a werewolf.
     */
    private static final double WEREWOLF_MULTIPLIER = 2.0;

    /**
     * Christmas magic lost by each humanoid who witnesses a devouring.
     */
    private static final int WITNESS_MAGIC_LOSS = 30;

    /**
     * Computes the chance for a humanoid to be devoured by a creature.
     *
     * @param humanoid the humanoid that may be devoured
     * @param creature the creature that may devour it
     * @return the chance, between 0 and 1
     */
    double computeDevourChance(Humanoid humanoid, Creature creature) {
        double chance = BASE_CHANCE;
        if (humanoid.isResting()) {
            chance = RESTING_CHANCE;
        }
        else if (humanoid.isNoisy()) {
            chance = NOISY_CHANCE;
        }
        if (creature instanceof Werewolf) {
            chance *= WEREWOLF_MULTIPLIER;
        }
        return Math.min(1.0, chance);
    }

    public void trigger(Building building, Random random) {
        List<Humanoid> humanoids = new ArrayList<>();
        List<Creature> creatures = new ArrayList<>();

        for (GameCharacter character : building.getCharacters()) {
            if (character instanceof Humanoid humanoid) {
                humanoids.add(humanoid);
            } else if (character instanceof Creature creature) {
                creatures.add(creature);
            }
        }

        if (humanoids.isEmpty() || creatures.isEmpty()) {
            return;
        }

        Creature creature = creatures.get(random.nextInt(creatures.size()));

        List<Humanoid> devoured = new ArrayList<>();
        for (Humanoid humanoid : humanoids) {
            if (random.nextDouble() < computeDevourChance(humanoid, creature)) {
                devoured.add(humanoid);
            }
        }

        for (Humanoid victim : devoured) {
            building.removeCharacter(victim);
            humanoids.remove(victim);
            System.out.println(Colors.YELLOW + creature.getName() + " a dévoré " + victim.getName() + " !" + Colors.RESET);
        }

        if (!devoured.isEmpty()) {
            for (Humanoid witness : humanoids) {
                witness.decreaseChristmasMagic(WITNESS_MAGIC_LOSS);
            }
        }
    }
}