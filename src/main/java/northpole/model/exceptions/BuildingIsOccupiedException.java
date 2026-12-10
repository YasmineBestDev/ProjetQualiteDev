package northpole.model.exceptions;
/** Thrown when a building must be empty but is occupied. */
public class BuildingIsOccupiedException extends RuntimeException {
    /**
     * Creates the exception.
     *
     * @param message the error message
     */
    public BuildingIsOccupiedException(String message) {
        super(message);
    }
}