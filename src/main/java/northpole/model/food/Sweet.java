package northpole.model.food;

/**
 * Sweets sold in the candy shop.
 */
public enum Sweet implements Food {

    CANDY_CANE(10),
    CANDY(15);

    private final int nutritionalValue;

    Sweet(int nutritionalValue) {
        this.nutritionalValue = nutritionalValue;
    }

    /**
     * Returns the nutritional value for each sweet.
     */
    @Override
    public int getNutritionalValue() {
        return nutritionalValue;
    }
}
