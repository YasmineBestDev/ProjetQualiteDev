package northpole.model.exceptions;
/** Thrown when a building is full. */
public class BuildingIsFullException extends RuntimeException {
    /**
     * Creates the exception.
     *
     * @param message the error message
     */
    public BuildingIsFullException(String message) {
        super(message);
    }
}