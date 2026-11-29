package northpole.model.exceptions;

public class BuildingAlreadyCleanException extends RuntimeException {

    public BuildingAlreadyCleanException(String message) {
        super(message);
    }
}