# ProjetQualiteDev
```mermaid
classDiagram
    class GameCharacter {
        <<sealed_abstract>>
        -name String
        -gender char
        -age int
        -hungerMetric int
        -tirednessMetric int
        -isResting boolean
        -isNoisy boolean
        -christmasMagicMetric int
        +makeASound()* String
        +move() void
        +eat(Food food) void
        +rest() void
        +becomeActive() void
        +increaseChristmasMagic(int amount) void
        +decreaseChristmasMagic(int amount) void
        +toString() String
    }

    class Humanoid {
        <<sealed_abstract>>
    }

    class Elf {
        <<final>>
        -ElfState state
        +becomePrankster() void
        +becomeNormal() void
        +playPrank(Prank prank, List~GameCharacter~ witnesses) void
    }

    class PostmanElf {
        <<final>>
    }

    class ChristmasFairy {
        <<final>>
    }

    class VisitingChild {
        <<final>>
        +increaseChristmasMagic(int amount) void
    }

    Humanoid <|-- Elf
    Humanoid <|-- PostmanElf
    Humanoid <|-- ChristmasFairy
    Humanoid <|-- VisitingChild

    class Creature {
        <<sealed_abstract>>
    }

    Creature ..> Humanoid: devours

    class Reindeer {
        <<final>>
    }

    class Werewolf {
        <<final>>
    }

    class LivingSnowman {
        <<final>>
        -int timeIndoors
        +melt() void
        -boolean melted
        +stayIndoors() void
        +leaveIndoors() void
        +isMelted() boolean
    }

    class NorthSpirit {
        <<final>>
    }

    Creature <|-- Reindeer
    Creature <|-- Werewolf
    Creature <|-- LivingSnowman
    Creature <|-- NorthSpirit
    GameCharacter <|-- Humanoid
    GameCharacter <|-- Creature

    class BasicFood {
        <<enumeration>>
        BISCUITS,
        HOT_CHOCOLATE,
        MARSHMALLOWS,
        OATMEAL
        -int nutritionalValue
        +getNutritionalValue() int
    }

    class Sweet {
        <<enumeration>>
        CANDY_CANE,
        CANDY
        -int nutritionalValue
        +getNutritionalValue() int
    }

    class Food {
        <<sealed_interface>>
        +getNutritionalValue() int
    }

    Food <|.. BasicFood
    Food <|.. Sweet
    GameCharacter ..> Food: eats

    class Entertainable {
        <<interface>>
        +entertain() void
    }

    Entertainable <|.. Elf
    Entertainable <|.. VisitingChild

    class Worker {
        <<interface>>
        +work() void
    }

    Worker <|.. Elf
    Worker <|.. PostmanElf
    Worker <|.. ChristmasFairy

    class FantasticBeing {
        <<interface>>
        +behaveFantastically() void
    }

    FantasticBeing <|.. Elf
    FantasticBeing <|.. ChristmasFairy
    FantasticBeing <|.. Werewolf
    FantasticBeing <|.. LivingSnowman
    FantasticBeing <|.. NorthSpirit

    class ElfState {
        <<interface>>
        +prank(Prank prank, List~GameCharacter~ witnesses) void
    }

    class PranksterState {
        +prank(Prank prank, List~GameCharacter~ witnesses) void
    }

    class NormalState {
        +prank(Prank prank, List~GameCharacter~ witnesses) void
    }
    Elf --> ElfState : state
    ElfState <|.. PranksterState
    ElfState <|.. NormalState

    class Prank {
        <<enumeration>>
        MAGIC_MILK,
        SOCK_SOUP,
        ROLLED_TOILET_PAPER,
        WIGGLY_EYES,
        ZIP_LINE
        -int prankIntensity
        +getPrankIntensity() int
    }

    PranksterState ..> Prank : uses
    ElfState ..> Prank : uses
    
    class FuneralEncounter {
        -double RESTING_CHANCE$
        -double NOISY_CHANCE$
        -double WEREWOLF_MULTIPLIER$
        -int WITNESS_MAGIC_LOSS$
        -Random random
        +trigger(List~Building~ buildings) void
        ~ computeDevourChance(Humanoid, Creature) double
    }
    FuneralEncounter ..> Building
    FuneralEncounter ..> Humanoid
    FuneralEncounter ..> Creature

    class Building {
        <<sealed_abstract>>
        -double area
        -int capacity
        -Cleanliness cleanliness
        -int numberOfCharacters
        -List~GameCharacter~ characters
        +toString() String
        +welcome(GameCharacter c) void
        +clean() void
        +canAccept(GameCharacter c) boolean
        +leave(GameCharacter c) void
        +isOpen() boolean
        +canBeMaintained() boolean
        +runActivities() void
    }

    class Cleanliness {
        <<enumeration>>
        BAD
        CORRECT
        GOOD
    }

    Building --> Cleanliness: cleanliness
    Building "1" --> "*" GameCharacter
    class SantaHouse {
    }

    class ClockTower {
        +getTotalMagic() int
        +getTime() String
    }

    class Cabin {
    }

    class Enclosure {
        -boolean open
    }

    class CandyShop {
    }

    class Workshop {
    }

    class PostOffice {
    }

    class MagicSchool {
    }

    class ToyShop {
    }

    class Playground {
    }

    class Reserve {
        -Map~Food,Integer~ stock
        -int maxQuantity
        +addFood(Food food, int quantity) void
        +takeFood(Food food) boolean
    }

    Building <|-- SantaHouse
    Building <|-- ClockTower
    Building <|-- Cabin
    Building <|-- Enclosure
    Building <|-- CandyShop
    Building <|-- Workshop
    Building <|-- PostOffice
    Building <|-- MagicSchool
    Building <|-- ToyShop
    Building <|-- Playground
    Building <|-- Reserve
    CandyShop ..> Reserve
    Reserve ..> Food: stocks

    class SantaClaus {
        <<singleton>>
        -INSTANCE$ SantaClaus
        -SantaClaus()
        +getInstance()$ SantaClaus
        +examine(Building building) void
        +requestMaintenance(Building building) void
        +transfer(GameCharacter character, Building from, Building to) void
    }

    class SantaVillage {
        -SantaClaus santaClaus
        -maxArea double
        -maxCapacity int
        -List~Building~ buildings
        -int winThreshold
        -int loseThreshold
        +displayNumberCharacters() void
        +displayBuildingsCharacters() void
    }

    SantaVillage --> SantaClaus
    SantaVillage "1" --> "*" Building

    class Main {
        -MAX_ACTIONS: int
        +main(String[] args) void
        +hungerThread() void
        +cleanlinessThread() void
        +foodThread() void
        +soundThread() void
        +funeralThread() void
        +userHandler() void
    }

```
    