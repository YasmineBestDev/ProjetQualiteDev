0```mermaid
classDiagram

    class Werewolf {
        -sex Sex
        -age Age
        -strength int
        -impulsivenessFactor int
        -dominationsExercised int
        -dominationsSuffered int
        -rank Character
        -pack Pack
        -colony Colony
        -location String
        -isHuman boolean
        +getColony() Colony
        +getLocation() String
        +computeLevel() int
        +computeDominanceFactor() int
        +isLone() boolean
        +isAlpha() boolean
        +isOmega() boolean
        +canHowl() boolean
        +canHear() boolean
        +howl(HowlType type) Howl
        +listen(Howl howl) void
        +dominate(Werewolf target) boolean
        +acceptSubmission(Werewolf aggressor) void
        +showAggressivity(Werewolf aggressor) void
        +lowerRank() void
        +joinPack(Pack pack) void
        +leavePack() void
        +goHuman() void
        +grow() void
        +toString() String
    }

    class Howl {
        -type HowlType
        -sender Werewolf
        +getType() HowlType
        +getSender() Werewolf
        +toString() String
    }

    class Pack {
        -location String
        -members List~Werewolf~
        -alphaCouple Couple
        +getColony() Colony
        +getLocation() String
        +getMembers() List~Werewolf~
        +getLeadingCouple() Couple
        +getAlphaMale() Werewolf
        +getAlphaFemale() Werewolf
        +getRankOf(Werewolf w) Character
        +setRank(Werewolf w, char rank) void
        +buildHierarchy(List~Werewolf~ wolves) void
        -sortByStrength(List~Werewolf~ wolves) void$
        +addMember(Werewolf w) void
        +removeMember(Werewolf w) void
        +formCouple(Werewolf maleAlpha) void
        +dethroneCouple() void
        +reproduce() List~Werewolf~
        +decreaseRanks() void
        +declareOmega(Werewolf w) void
        +ranking() String
        +toStringMembers() String
        +toString() String
    }

    class Couple {
        -male Werewolf
        -female Werewolf
        +getMale() Werewolf
        +getFemale() Werewolf
        +reproduce() List~Werewolf~
        +toString() String
    }

    class Colony {
        -packs List~Pack~
        -loneWolves List~Werewolf~
        -matingSeason boolean
        +simulate() void
        +displayAllLycanthropes() String
        +dispatchHowl(Howl howl) void
        +isLocationFree(String location) boolean
        +packAt(String location) Pack
        +addPack(Pack pack) void
        +removePack(Pack pack) void
        +addLoneWolf(Werewolf w) void
        +moveLoneWolf(Werewolf w, String location) void
        +disperse(Werewolf w) void
        +formPack(String location) Pack
        +handleFailedChallenge(Werewolf aggressor) void
        +handleSuccessfulAlphaChallenge() void
        +createPackIfNeeded() void
        +checkMatingSeason() void
        +evolveHierarchies() void
        +ageSomeLycanthropes() void
        +generateRandomHowls() void
        +transformSomeIntoHumans() void
    }

    class Age {
        <<enumeration>>
        YOUNG
        ADULT
        OLD
    }

    class Sex {
        <<enumeration>>
        MALE
        FEMALE
    }

    class HowlType {
        <<enumeration>>
        PACK_BELONGING
        DOMINATION
        SUBMISSION
        AGGRESSIVITY
    }

    Werewolf --> Age
    Werewolf --> Sex
    Werewolf "1" --> "0..*" Howl : emet
    Howl --> HowlType
    Pack "0..1" o-- "0..*" Werewolf : membres
    Pack "1" o-- "0..1" Couple : couple alpha
    Couple "0..1" o-- "2" Werewolf : male, femelle
    Colony "1" o-- "0..*" Pack
    Colony "1" o-- "0..*" Werewolf : solitaires

```
