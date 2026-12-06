package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;
import northpole.model.food.Food;

import java.util.HashMap;
import java.util.Map;


/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class Reserve extends Building {

    private final Map<Food, Integer> stock = new HashMap<>();
    private final int maxQuantity;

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
}
