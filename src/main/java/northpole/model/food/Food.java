package northpole.model.food;

/**
 * @author Adam Mankai
 */

public sealed interface Food permits BasicFood, Sweet {

    int getNutritionalValue();
}