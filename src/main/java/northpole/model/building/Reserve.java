package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;
import northpole.model.food.Food;
import northpole.model.food.BasicFood;
import northpole.model.food.Sweet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import java.util.HashMap;
import java.util.Map;

/**
 * Storage building holding limited quantities of various {@link Food} items.
 * Cannot welcome any characters and automatically replenishes stock over time.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class Reserve extends Building {

    private final Map<Food, Integer> stock = new HashMap<>();
    private final int maxQuantity;
    private static final double GROWTH_CHANCE = 0.5;
    private static final int GROWTH_QUANTITY = 3;

    /**
     * Creates a food reserve with the specified area and maximum stock per food type.
     *
     * @param area        the surface area of the reserve
     * @param maxQuantity the maximum quantity storable for each food type (must be strictly positive)
     * @throws IllegalArgumentException if {@code maxQuantity <= 0}
     */
    public Reserve(double area, int maxQuantity) {
        super(area, 0);
        if (maxQuantity <= 0) {
            throw new IllegalArgumentException("La quantité maximum doit être positive.");
        }
        this.maxQuantity = maxQuantity;
    }

    /**
     * Adds a given quantity of food to the reserve, capped at {@code maxQuantity}.
     *
     * @param food     the type of food to add (must not be null)
     * @param quantity the amount to add (must be strictly positive)
     * @throws IllegalArgumentException if {@code food} is null or {@code quantity <= 0}
     */
    public void addFood(Food food, int quantity) {
        if (food == null || quantity <= 0) {
            throw new IllegalArgumentException("Nourriture ou quantité invalide.");
        }
        stock.put(food, Math.min(maxQuantity, getStock(food) + quantity));
    }

    /**
     * Consumes one unit of the specified food from the reserve if available.
     *
     * @param food the type of food requested
     * @return {@code true} if one unit was taken, {@code false} if out of stock
     */
    public boolean takeFood(Food food) {
        int quantity = getStock(food);
        if (quantity == 0) {
            return false;
        }
        stock.put(food, quantity - 1);
        return true;
    }

    /**
     * Returns the current stock quantity for a given food type.
     *
     * @param food the food type to query
     * @return the available quantity, or {@code 0} if none is stored
     */
    public int getStock(Food food) {
        return stock.getOrDefault(food, 0);
    }

    /**
     * Always denies entry since a reserve cannot welcome characters.
     *
     * @param character the character attempting to enter
     * @throws CharacterNotAllowedException always thrown
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        throw new CharacterNotAllowedException("Une réserve n'accueille pas de personnages.");
    }

    /**
     * Performs no character activities as a reserve is always unoccupied.
     */
    public void runActivities(){}

    /**
     * Advances simulation time and randomly replenishes available food stocks.
     *
     * @param random the random generator used for stock replenishment
     */
    @Override
    public void passTime(Random random) {
        super.passTime(random);
        for (Food food : allFoods()) {
            if (random.nextDouble() < GROWTH_CHANCE) {
                addFood(food, GROWTH_QUANTITY);
            }
        }
    }

    private static List<Food> allFoods() {
        List<Food> foods = new ArrayList<>();
        foods.addAll(Arrays.asList(BasicFood.values()));
        foods.addAll(Arrays.asList(Sweet.values()));
        return foods;
    }

    /**
     * Formats the current inventory of non-empty food stocks in the reserve.
     *
     * @return a human-readable summary of stored food items
     */
    @Override
    public String getDetails() {
        String details = "  Stock :";
        boolean empty = true;
        for (Food food : allFoods()) {
            if (getStock(food) > 0) {
                details += "\n    " + food + " : " + getStock(food);
                empty = false;
            }
        }
        if (empty) {
            details += " vide";
        }
        return details;
    }
}
