package northpole.model.food;

/** Everyday food available in the village. */
public enum BasicFood implements Food {

    BISCUITS(10),
    HOT_CHOCOLATE(15),
    MARSHMALLOWS(5),
    OATMEAL(20);

    private final int nutritionalValue;

    BasicFood(int nutritionalValue) {
        this.nutritionalValue = nutritionalValue;
    }
    /** Returns the nutritional value for each basic food. */
    @Override
    public int getNutritionalValue() {
        return nutritionalValue;
    }
}
