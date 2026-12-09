package northpole.model.exceptions;

public class BuildingIsOccupiedException extends RuntimeException {

    public BuildingIsOccupiedException(String message) {
        super(message);
    }
}