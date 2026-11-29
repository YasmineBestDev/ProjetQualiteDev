package northpole.model.village;

/**
 * Santa Claus of the village: only one instance exists (Singleton).
 *
 * @author Adam Mankai
 */

public class SantaClaus {

    private static SantaClaus santa;

    private SantaClaus() {

    }

    /**
     * Returns the only Santa Claus, creating it on the first call.
     *
     * @return the unique Santa Claus
     */

    public static SantaClaus getInstance() {
        if (santa == null) {
            santa = new SantaClaus();
        }
        return santa;
    }
}
