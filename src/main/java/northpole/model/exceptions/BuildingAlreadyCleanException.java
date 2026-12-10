package northpole.model.exceptions;
/** Thrown when a building is already clean. */

public class BuildingAlreadyCleanException extends RuntimeException {
    /**
     * Creates the exception.
     *
     * @param message the error message
     */
    public BuildingAlreadyCleanException(String message) {
        super(message);
    }
}