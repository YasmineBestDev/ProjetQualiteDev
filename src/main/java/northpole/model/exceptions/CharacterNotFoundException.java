package northpole.model.exceptions;
/** Thrown when the character is not in the building. */
public class CharacterNotFoundException extends RuntimeException {
    /**
     * Creates the exception.
     *
     * @param message the error message
     */
    public CharacterNotFoundException(String message) {
        super(message);
    }
}