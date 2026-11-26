package northpole.model.character;

/** A humanoid character of the village. */

public abstract sealed class Humanoid extends GameCharacter
        permits Elf, PostmanElf, ChristmasFairy, VisitingChild {
}
