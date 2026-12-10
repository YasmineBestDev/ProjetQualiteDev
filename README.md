# ProjetQualiteDev

## 1. Présentation

Ce projet a été développé par Yasmine Djebir, Adam Mankai et Gabriel Gouin en suivant les consignes des tp de Mickael Martin Nevot. Il a nécessité plusieurs semaines de travail et consiste en l'implémentation d'une simulation d'un village du père noël vivant et composé de différents types de créatures et de bâtiments. De nombreux évènements peuvent arriver dans ce village notamment des rencontres funèbres où malhreureusement dse pauvres créatures innocentes se font dévorer vivants par de terrifiant loup-garous présent dans les environ sous forme de meutes organisé suivant une hiérarchie stricte ne profitant pas aux plus faibles. Heureusement la magie de noël reste présente dans ce merveilleux village, du moins tant que vous vous en occupez...

### 2. Lancer le jeu

1. **Prérequis** : Java 17 et Maven installés.

2. **Récupérer le projet** : avec un `git clone` du dépôt `YasmineBestDev/ProjetQualiteDev`, puis `cd ProjetQualiteDev`.

3. **Compiler et lancer le jeu** avec deux commandes :

```
mvn compile
java -cp target/classes northpole.model.village.SantaVillage
```

Dans IntelliJ, on peut aussi lancer la méthode `main` de la classe `SantaVillage` avec la flèche verte.

4. **Lancer les tests** : `mvn verify` exécute les tests JUnit et génère le rapport de couverture JaCoCo, disponible dans `target/site/jacoco/index.html`.

## 3. Règles du jeu

Le jeu se joue au tour par tour (10 tours).

Chaque tour, le temps passe : les personnages ont faim, se fatiguent et font du bruit, et les lycanthropes peuvent rencontrer des humanoïdes. Ensuite, le village s'affiche.

On dispose de 3 actions par tour, grâce au menu :
- examiner un bâtiment ;
- nettoyer un bâtiment ;
- transférer un personnage.

Saisir `0` termine le tour.
## 4. Architecture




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


## 5. Modèles de conception



## 6. Qualité



## 7. Clôture du travail

Cette SAE nous a permis de progresser énormément dans le langage de programmation JAVA notamment dans l'implémentation de design pattern(modèle de conception en français), tel que le singleton pour la création du Père-Noël ou encore l'état comme vu plus haut.  
Cependant le point le plus important ou nous avons progressé et appris de nos erreurs est celui de l'organisation du travail en équipe. Même après quasiment un an et demi de projet de groupe à l'IUT nous nous sommes rendu compte de la difficulté de développer un projet dans lequel de nombreuses dépendances existe et qui ont créé une quantité considérable de problèmes lors de l'implémentation de la colonie de lycanthrope. Une mauvaise répartition des tâches a conduit à des difficulté de fusionner le travail afin de tester le projet et tout autant problèmatique à des impossibilité de merge sur le dépôt git.  
Heureusement nous avons réussi à surmonter ce problème et à finaliser un travail qualitatif qui nous pensons répondra aux attentes du sujet.

## 8. Sources

https://www.mickael-martin-nevot.com/
    