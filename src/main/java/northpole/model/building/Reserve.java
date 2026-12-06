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
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class Reserve extends Building {

    private final Map<Food, Integer> stock = new HashMap<>();
    private final int maxQuantity;
    private static final double GROWTH_CHANCE = 0.5;
    private static final int GROWTH_QUANTITY = 3;

    public Reserve(double area, int maxQuantity) {
        super(area, 0);
        if (maxQuantity <= 0) {
            throw new IllegalArgumentException("La quantité maximum doit être positive.");
        }
        this.maxQuantity = maxQuantity;
    }

    public void addFood(Food food, int quantity) {
        if (food == null || quantity <= 0) {
            throw new IllegalArgumentException("Nourriture ou quantité invalide.");
        }
        stock.put(food, Math.min(maxQuantity, getStock(food) + quantity));
    }


    public boolean takeFood(Food food) {
        int quantity = getStock(food);
        if (quantity == 0) {
            return false;
        }
        stock.put(food, quantity - 1);
        return true;
    }

    public int getStock(Food food) {
        return stock.getOrDefault(food, 0);
    }

    @Override
    protected void checkCanWelcome(GameCharacter character) {
        throw new CharacterNotAllowedException("Une réserve n'accueille pas de personnages.");
    }
    
    public void runActivities(){}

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
