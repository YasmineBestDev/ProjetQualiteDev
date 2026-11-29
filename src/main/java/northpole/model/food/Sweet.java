package northpole.model.food;

/* Sweets sold in the candy shop. */

public enum Sweet implements Food {

    CANDY_CANE(10),
    CANDY(15);

    private final int nutritionalValue;

    Sweet(int nutritionalValue) {
        this.nutritionalValue = nutritionalValue;
    }

    @Override
    public int getNutritionalValue() {
        return nutritionalValue;
    }
}
