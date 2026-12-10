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
        +trigger(Building building, Random random) void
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
        +welcomeCharacter(GameCharacter character) void
        +clean() void
        +canWelcome(GameCharacter character) boolean
        +removeCharacter(GameCharacter character) void
        +isOpen() boolean
        +passTime(Random random) void
        +runActivities()* void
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
        +getTotalMagic(List~Building~ buildings) int
        +getTime() String
    }

    class Cabin {
    }

    class Enclosure {
        -boolean open
    }

    class CandyShop {
    }

    class WorkShop {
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
        +getStock(Food food) int
        +passTime(Random random) void
    }

    Building <|-- SantaHouse
    Building <|-- ClockTower
    Building <|-- Cabin
    Building <|-- Enclosure
    Building <|-- CandyShop
    Building <|-- WorkShop
    Building <|-- PostOffice
    Building <|-- MagicSchool
    Building <|-- ToyShop
    Building <|-- Playground
    Building <|-- Reserve
    CandyShop ..> Reserve
    Reserve ..> Food: stocks

    class SantaClaus {
        <<singleton>>
        -santa SantaClaus$
        -SantaClaus()
        +getInstance()$ SantaClaus
        +examine(Building building) void
        +requestCleaning(Building building) void
        +transfer(GameCharacter character, Building from, Building to) void
    }

    class SantaVillage {
        -SantaClaus santa
        -maxArea double
        -maxCapacity int
        -List~Building~ buildings
        -Difficulty difficulty
        -Colony colony
        -int NUMBER_OF_TURNS$
        -int LOSE_THRESHOLD$
        +passTime(Random random) void
        +countCharacters() int
        +getTotalMagic() int
        +getStatus() GameStatus
        +displayCharacters() void
        +displayMagic() void
        +main(String[] args)$ void
    }

    SantaVillage --> SantaClaus
    SantaVillage "1" --> "*" Building

    class Main {
        +main(String[] args)$ void
    }

    Main ..> SantaVillage

```

### Compléments : colonie, menu et difficulté

Le diagramme ci-dessus est celui du TD3 (le village). Les diagrammes suivants montrent les classes ajoutées ensuite : la colonie de lycanthropes (TD4), puis le menu, la difficulté et l'état de la partie.

**La colonie de lycanthropes (TD4)** (le même diagramme est dans `Werewolf.md`)

```mermaid
classDiagram

    class Werewolf {
        <<final>>
        -sex Sex
        -ageCategory Age
        -strength int
        -impulsivenessFactor int
        -dominationsExercised int
        -dominationsSuffered int
        -rank char
        -pack Pack
        +getSex() Sex
        +getAgeCategory() Age
        +getStrength() int
        +getImpulsivenessFactor() int
        +getDominationsExercised() int
        +getDominationsSuffered() int
        +getRank() char
        +setRank(char rank) void
        +getPack() Pack
        +getLevel() int
        +getDominationFactor() int
        +isLone() boolean
        +isAlpha() boolean
        +isOmega() boolean
        +isAlphaFemale() boolean
        +canHowl() boolean
        +canHear() boolean
        +howl(HowlType type) Howl
        +listen(Howl howl) boolean
        +canTryToDominate(Werewolf target) boolean
        +dominate(Werewolf target) boolean
        +lowerRank() void
        +joinPack(Pack pack) void
        +leavePack() void
        +clearPack() void
        +resetDominations() void
        +getLeaveChance() double
        +goHuman(Random random) boolean
        +grow() void
        +getSummary() String
        +toString() String
    }

    class Creature {
        <<sealed_abstract>>
    }

    class Howl {
        -type HowlType
        -emitter Werewolf
        +getType() HowlType
        +getEmitter() Werewolf
        +getSummary() String
    }

    class HowlExchange {
        +packAnswers(Howl howl, Collection~Werewolf~ packMembers, Random random) List~Howl~
        +outsideAnswers(Howl howl, Collection~Werewolf~ listeners, Random random) List~Howl~
    }

    class Pack {
        <<final>>
        -location String
        -members List~Werewolf~
        -alphaCouple Couple
        +getLocation() String
        +getMembers() List~Werewolf~
        +getLeadingCouple() Couple
        +getAlphaMale() Werewolf
        +getAlphaFemale() Werewolf
        +setRank(Werewolf wolf, char rank) void
        +declareOmega(Werewolf wolf) void
        +buildHierarchy(List~Werewolf~ wolves) void
        -sortByStrength(List~Werewolf~ wolves) void$
        +addMember(Werewolf wolf) void
        +removeMember(Werewolf wolf) void
        +formCouple(Werewolf newAlphaMale) void
        +reproduce(Random random) List~Werewolf~
        +decreaseRanks() void
        +ranking() String
        +toStringMembers() String
        +toString() String
    }

    class Couple {
        -male Werewolf
        -female Werewolf
        +getMale() Werewolf
        +getFemale() Werewolf
        +includes(Werewolf werewolf) boolean
        +haveBabies(Random random) List~Werewolf~
        +getSummary() String
    }

    class Colony {
        -enclosure Enclosure
        -packs List~Pack~
        -howlExchange HowlExchange
        -turn int
        +addPack(Pack pack) void
        +getPacks() List~Pack~
        +iterator() Iterator~Pack~
        +isBreedingSeason() boolean
        +getWerewolves() List~Werewolf~
        +getSolitaries() List~Werewolf~
        +getSummary() String
        +passTime(Random random) void
        +emitHowl(Howl howl, Random random) List~Howl~
        ~foundNewPack() void
        ~breed(Random random) void
        ~evolveHierarchies(Random random) void
        ~ageWerewolves(Random random) void
        ~exchangeHowls(Random random) void
        ~transformWerewolves(Random random) void
        -tryToDominate(Pack pack, Werewolf aggressor, Werewolf target, Random random) void
        -aggressorWins(Pack pack, Werewolf aggressor, Werewolf target, boolean targetWasAlphaMale) void
        -aggressorLoses(Pack pack, Werewolf aggressor, Werewolf target, boolean targetWasAlphaMale, Random random) void
        -makeOmegasLeave(Pack pack, Random random) void
        -repairAlphaCouples() void
        -removeEmptyPacks() void
        -pickOne(List~T~ elements, Random random)$ T
    }

    class Iterable {
        <<interface>>
        +iterator() Iterator
    }

    class Age {
        <<enumeration>>
        YOUNG
        ADULT
        OLD
        +next() Age
    }

    class Sex {
        <<enumeration>>
        MALE
        FEMALE
    }

    class HowlType {
        <<enumeration>>
        PACK
        DOMINATION
        SUBMISSION
        AGGRESSIVENESS
    }

    Creature <|-- Werewolf
    Iterable <|.. Colony
    Werewolf --> Age
    Werewolf --> Sex
    Werewolf ..> Howl : emet
    Howl --> HowlType
    Howl --> Werewolf : emetteur
    HowlExchange ..> Howl : reponses
    Pack "0..1" o-- "0..*" Werewolf : membres
    Pack "1" o-- "0..1" Couple : couple alpha
    Couple "0..1" o-- "2" Werewolf : male, femelle
    Colony "1" o-- "0..*" Pack
    Colony --> HowlExchange
    Colony --> Enclosure
    Colony ..> Werewolf : solitaires

```

**Le menu (paquet `command`), le patron Commande**

```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute() void
        +getLabel() String
    }

    class Menu {
        -List~Command~ commands
        -ConsoleReader reader
        +run(int maxActions) void
    }

    class ConsoleReader {
        -Scanner scanner
        +readInt(String prompt) int
        +chooseBuilding(SantaVillage village, String prompt) Building
        +chooseBuilding(List~Building~ buildings, String prompt) Building
    }

    class ExamineBuildingCommand {
        -SantaClaus santa
        -SantaVillage village
        -ConsoleReader reader
    }

    class CleanBuildingCommand {
        -SantaClaus santa
        -SantaVillage village
        -ConsoleReader reader
    }

    class TransferCharacterCommand {
        -SantaClaus santa
        -SantaVillage village
        -ConsoleReader reader
    }

    class ViewColonyCommand {
        -SantaVillage village
    }

    Command <|.. ExamineBuildingCommand
    Command <|.. CleanBuildingCommand
    Command <|.. TransferCharacterCommand
    Command <|.. ViewColonyCommand
    Menu "1" --> "*" Command : commands
    Menu --> ConsoleReader
    ExamineBuildingCommand --> ConsoleReader
    CleanBuildingCommand --> ConsoleReader
    TransferCharacterCommand --> ConsoleReader
    ExamineBuildingCommand --> SantaClaus
    CleanBuildingCommand --> SantaClaus
    TransferCharacterCommand --> SantaClaus
    ExamineBuildingCommand --> SantaVillage
    CleanBuildingCommand --> SantaVillage
    TransferCharacterCommand --> SantaVillage
    ViewColonyCommand --> SantaVillage
```

**La difficulté et l'état de la partie**

```mermaid
classDiagram
    class SantaVillage {
        -Difficulty difficulty
        -Colony colony
        +setDifficulty(Difficulty difficulty) void
        +getStatus() GameStatus
        +passTime(Random random) void
    }

    class Difficulty {
        <<enumeration>>
        EASY
        MEDIUM
        HARD
        -String label
        -int winThreshold
        +getWinThreshold() int
        +fromChoice(int choice)$ Difficulty
    }

    class GameStatus {
        <<enumeration>>
        IN_PROGRESS
        WON
        LOST
    }

    SantaVillage --> Difficulty
    SantaVillage ..> GameStatus : getStatus
```



## 5. Modèles de conception

**Singleton** : `SantaClaus`, `ClockTower` et `SantaHouse`.
- *Quoi* : la classe n'a qu'une seule instance, qu'on récupère avec `getInstance()`.
- *Pourquoi* : il n'y a qu'un Père Noël, une tour de l'horloge et une maison du Père Noël dans le village. Le constructeur est privé, donc personne ne peut en créer un deuxième par erreur.

**Commande (Command)** : `Command`, `Menu`, `ExamineBuildingCommand`, `CleanBuildingCommand`, `TransferCharacterCommand`, `ViewColonyCommand`.
- *Quoi* : chaque action du menu est un objet avec une méthode `execute()` et un libellé.
- *Pourquoi* : pour ajouter une action (comme « Voir la colonie »), on crée une classe et on l'ajoute à la liste du menu, sans changer le code du menu.

**État (State)** : `ElfState`, avec `PranksterState` et `NormalState`.
- *Quoi* : l'elfe garde un objet « état » qui décide de son comportement.
- *Pourquoi* : un elfe farceur et un elfe normal ne réagissent pas pareil. Le changement d'état remplace de gros `if` dans `Elf`. Ici il n'y a que deux états, donc le gain est petit. Le pattern serait encore plus utile avec plus d'états.
- *Pourquoi pas Décorateur* : un décorateur ajoute un comportement par-dessus un autre, et on peut en empiler plusieurs. Ici les deux états s'excluent, l'elfe est farceur ou normal, jamais les deux, et il peut redevenir normal. Il garde un seul objet « état » qu'il remplace, donc c'est un État.

**Méthode patron (Template Method)** : `Building`, avec `runActivities()`.
- *Quoi* : la méthode `passTime(Random random)` de `Building` fixe les étapes d'un tour dans le bâtiment : le bâtiment peut se salir, puis il lance ses activités avec `runActivities()` (méthode abstraite), puis il s'occupe des bonhommes de neige présents.
- *Pourquoi* : chaque bâtiment a ses propres activités (le Terrain de jeux, l'École de magie, l'Atelier…), mais le déroulé d'un tour reste le même pour tous. Ce déroulé est écrit une seule fois dans `Building`, et les sous-classes ne redéfinissent que `runActivities()`.
- *Remarque* : `ClockTower`, `SantaHouse` et `Reserve` ont un `runActivities()` vide. Ces bâtiments n'ont pas d'activité propre, et la méthode sert juste de point d'accroche.


**Types scellés (`sealed`)** : `GameCharacter permits Humanoid, Creature` et `Building permits Playground, CandyShop, MagicSchool, …`.
- *Pourquoi* : le compilateur connaît toutes les sous-classes possibles. On ne peut pas ajouter un type de personnage ou de bâtiment par erreur, et les `instanceof` sont sûrs.

**Itérateur** : `Colony implements Iterable<Pack>`.
- *Pourquoi* : on parcourt les meutes avec `for (Pack pack : colony)`, sans exposer la liste interne.

**Généricité** : `Colony.pickOne(List<T>, Random)`.
- *Pourquoi* : on tire un élément au hasard dans une liste de n'importe quel type (loups, loups qui hurlent…) avec une seule méthode.

**Tri** : `Pack.sortByStrength`.
- *Quoi* : un tri par insertion écrit à la main, du plus fort au plus faible.

**Énumérations avec attributs** : `Age`, `Sex`, `Difficulty` (chaque valeur porte son libellé ou son seuil).



## 6. Qualité

- **Tests** : 269 tests JUnit 5.
- **Intégration continue** : GitHub Actions lance `mvn verify` à chaque pull request. Une PR rouge ne peut pas être fusionnée.
- **Hasard maîtrisé** : le `Random` est donné de l'extérieur aux classes de la colonie, donc les tests peuvent le fixer et donnent toujours le même résultat.
- **Git** : une branche par sujet, des pull requests relues par un autre membre de l'équipe, des messages de commit en français.
- **Équilibrage** : les seuils de victoire ont été réglés en mesurant la magie sur des parties automatiques.
- **Javadoc** : générée avec `mvn javadoc:javadoc`.

## 7. Clôture du travail

Cette SAE nous a permis de progresser énormément dans le langage de programmation JAVA notamment dans l'implémentation de design pattern(modèle de conception en français), tel que le singleton pour la création du Père-Noël ou encore l'état comme vu plus haut.  
Cependant le point le plus important ou nous avons progressé et appris de nos erreurs est celui de l'organisation du travail en équipe. Même après quasiment un an et demi de projet de groupe à l'IUT nous nous sommes rendu compte de la difficulté de développer un projet dans lequel de nombreuses dépendances existe et qui ont créé une quantité considérable de problèmes lors de l'implémentation de la colonie de lycanthrope. Une mauvaise répartition des tâches a conduit à des difficulté de fusionner le travail afin de tester le projet et tout autant problèmatique à des impossibilité de merge sur le dépôt git.  
Heureusement nous avons réussi à surmonter ce problème et à finaliser un travail qualitatif qui nous pensons répondra aux attentes du sujet.

## 8. Sources

https://www.mickael-martin-nevot.com/

  - Adam Mankai : assistant Claude pour : L'équilibrage du jeu (seuils de victoire, les niveaux de difficulté;) la Javadoc; La reformulation de passages du README, une partie des tests.
  - Gabriel Gouin: assistant Claude pour: une partie des test, aide pour la méthode buildhierarchie dans la classe pack et écriture de la javadoc. 

## 9. Où trouver chaque point du barème

| Point du barème | Où le trouver |
|---|---|
| Fonctionnel (village, TD3) | Lancer le jeu : section 2. Règles : section 3. Code : `src/main/java/northpole/model/` (dossiers `village`, `building`, `character`) |
| Fonctionnalités perfectionnées (colonie, TD4) | Classes `Colony` (`model/colony`), `Pack`, `Couple`, `Werewolf`, `Howl`, `HowlExchange`. Niveaux de difficulté : `Difficulty` |
| Tests unitaires et intégration continue | Tests : `src/test/java/northpole/` (dossiers `command` et `model`, plus `MainTest.java`), 269 tests JUnit 5. CI : `.github/workflows/ci.yml` |
| Qualité du code | Code relu en Pull Request par un autre membre du groupe. Noms simples, `if` toujours avec accolades, commentaires en français, Javadoc en anglais (section 6) |
| Architecture | Section 4 (diagramme UML) et paquets `northpole.model.*` et `northpole.command` |
| Javadoc | Dans les sources. Génération : `mvn javadoc:javadoc`, résultat dans `target/site/apidocs/index.html` |
| README | Ce fichier |
| Documents (conception, clôture, manuel) | `docs/conception.md`, `docs/cloture.md`, `docs/manuel-utilisation.md` |
| Liste des sources (usage de l'IA) | Section 8 de ce fichier |
| Gestion de version (Git) | Historique des commits, branches `feature/*` et Pull Requests du dépôt GitHub |
| Gestion de projet | Onglet *Issues* du dépôt GitHub |
| Threads | Non réalisés : ils sont prévus dans l'UML du TD3 (méthodes `…Thread`) mais ne sont pas implémentés dans le code |
| Tri | `Pack.sortByStrength` : tri par insertion écrit à la main (`northpole/model/pack/Pack.java`) |
| Généricité | `Colony.pickOne` : méthode générique `<T> T pickOne(List<T>, Random)` (`northpole/model/colony/Colony.java`), utilisée à plusieurs endroits de `Colony` |
| Collections et itérateurs | `Colony implements Iterable<Pack>` (on peut écrire `for (Pack pack : colony)`). Listes dans `Pack`, `Building` et `Colony` |
| Types scellés (`sealed`) | `GameCharacter` (autorisés : `Humanoid`, `Creature`), `Building`, `Food` (`northpole/model/…`) |
| Modèles de conception | Commande : `northpole/command`. Singleton : `SantaClaus`, `ClockTower`, `SantaHouse` (`getInstance()`). État : `ElfState`, `PranksterState`, `NormalState` (`northpole/model/prank`). Méthode patron : `Building.passTime()` et `runActivities()` |
| Exceptions | 6 exceptions dans `northpole/model/exceptions` : `CharacterAlreadyExistsException`, `CharacterNotAllowedException`, `CharacterNotFoundException`, `BuildingAlreadyCleanException`, `BuildingIsFullException`, `BuildingIsOccupiedException` |