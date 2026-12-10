package northpole.model.exceptions;
/** Thrown when the character is already in the building. */
public class CharacterAlreadyExistsException extends RuntimeException {
    /**
     * Creates the exception.
     *
     * @param message the error message
     */
    public CharacterAlreadyExistsException(String message) {
        super(message);
    }
}