package northpole.model.exceptions;
/** Thrown when the building does not accept this type of character. */
public class CharacterNotAllowedException extends RuntimeException {
    /**
     * Creates the exception.
     *
     * @param message the error message
     */
    public CharacterNotAllowedException(String message) {
        super(message);
    }
}
