package northpole.model.character;

/**
 * Sex of a werewolf.
 *
 * @author Adam Mankai
 */
public enum Sex {
    MALE,
    FEMALE;

    public static Sex fromGender(char gender) {
        if (gender == 'M') {
            return MALE;
        }
        return FEMALE;
    }
}