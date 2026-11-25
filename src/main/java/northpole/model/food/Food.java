package northpole.model.food;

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