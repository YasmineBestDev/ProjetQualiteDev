package northpole.model.food;
/**
 * @author Adam Mankai
 */
/**
 * Something a character can eat.
 */

public sealed interface Food permits BasicFood, Sweet {

    /**
     * Returns how much hunger this food removes.
     *
     * @return the nutritional value
     */
    int getNutritionalValue();
}