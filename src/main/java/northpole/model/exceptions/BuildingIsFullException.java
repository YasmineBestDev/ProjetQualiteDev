package northpole.model.exceptions;

public class BuildingIsFullException extends RuntimeException {

    public BuildingIsFullException(String message) {
        super(message);
    }
}