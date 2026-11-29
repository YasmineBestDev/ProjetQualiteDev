package northpole.model.prank;

/**
 * A prank that a prankster elf can play.
 *
 * @author Adam Mankai
 */
public enum Prank {
    /** Magic milk. */
    MAGIC_MILK(3),
    /** Sock soup. */
    SOCK_SOUP(2),
    /** Rolled toilet paper. */
    ROLLED_TOILET_PAPER(1),
    /** Wiggly eyes. */
    WIGGLY_EYES(1),
    /** Zip line. */
    ZIP_LINE(3);

    /** A prank can have some intensity */
    private final int prankIntensity;

    Prank(int prankIntensity) {
        this.prankIntensity = prankIntensity;
    }

    public int getPrankIntensity() {
        return prankIntensity;
    }
}