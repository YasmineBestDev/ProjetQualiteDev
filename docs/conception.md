## Conception

### 1. Objectif

Simulation d'un village du Père Noël (TD3) et d'une colonie de lycanthropes (TD4). Le joueur incarne le Père Noël : il place les personnages dans les bâtiments pour faire monter la magie de Noël du village.

### 2. Architecture

Le code est dans le paquet `northpole`. Les sous-paquets sont :

- `ability` : les capacités des personnages (travailler, se divertir, être fantastique).
- `building` : les bâtiments du village.
- `character` : les types de personnages.
- `colony` : l'organisation des meutes et des loups solitaires.
- `event` : les événements. Le seul présent est la rencontre funèbre, où des personnages peuvent être dévorés par des loups.
- `exceptions` : les exceptions du jeu.
- `food` : la nourriture.
- `howl` : les hurlements.
- `pack` : le fonctionnement d'une meute.
- `prank` : le lutin farceur.
- `village` : le village du Père Noël et la difficulté.
- `command` : les actions du menu.

### 3. Choix de conception

- Nous avons utilisé des **types scellés** (`sealed`) pour les personnages et les bâtiments, pour garantir qu'aucun type inattendu n'existe.
- `Age` et `Sex` sont des **énumérations**, pour avoir des comparaisons sûres et proches de la logique du sujet.
- Le hasard (`Random`) est donné de l'extérieur aux classes de la colonie : les tests peuvent le fixer et obtiennent toujours le même résultat.
- Les bébés sont nommés Bebe A, Bebe B, …, Bebe AA. Le nom d'un personnage refuse les chiffres, et un compteur statique continue de monter pendant tous les tests : nous convertissons donc le numéro en lettres (`numberToLetters`, dans `Couple`).
- Une meute ne se crée que dans un endroit qui n'en a pas déjà une, comme le demande le sujet.
- Un loup de meute ne peut pas être déplacé seul par le Père Noël, car sa place dépend de sa meute.

### 4. Modèles de conception

**Singleton** : `SantaClaus`, `ClockTower`, `SantaHouse`.
- *Problème* : il n'y a qu'un Père Noël, une tour de l'horloge et une maison du Père Noël. Avoir deux tours donnerait deux totaux de magie différents.
- *Solution* : constructeur privé et méthode statique `getInstance()` qui renvoie toujours le même objet.
- *Limite* : l'état d'un singleton est partagé, il faut y penser dans les tests.

**Commande** : `Command`, `Menu`, `ExamineBuildingCommand`, `CleanBuildingCommand`, `TransferCharacterCommand`, `ViewColonyCommand` (paquet `northpole.command`).
- *Problème* : sans pattern, le menu serait un gros `if` / `switch` sur le choix du joueur, à modifier à chaque nouvelle action.
- *Solution* : chaque action est un objet avec une méthode `execute()` et un libellé. Le menu garde une liste de commandes.
- *Bénéfice* : pour ajouter « Voir la colonie » (TD4), il a suffi d'écrire une classe et de l'ajouter à la liste, sans toucher aux autres commandes.

**État** : `ElfState`, `PranksterState`, `NormalState` (paquet `northpole.model.prank`).
- *Problème* : un elfe se comporte différemment selon qu'il est farceur ou normal. Sans pattern, `Elf` aurait des `if` partout.
- *Solution* : l'elfe garde un objet « état » et lui confie son comportement. Pour changer de comportement, il change d'objet.
- *Alternative* : le **Décorateur**. Un décorateur ajoute un comportement par-dessus un autre, et on peut en empiler plusieurs. Ici les deux états s'excluent : l'elfe est farceur ou normal, jamais les deux, et il peut redevenir normal. Le **Stratégie** est proche techniquement, mais dans notre cas c'est l'elfe lui-même qui change de mode au cours de sa vie, ce qui est l'idée de l'État.

**Méthode patron** : `Building.passTime(Random)` et `runActivities()`.
- *Problème* : tous les bâtiments suivent le même déroulé d'un tour, mais chacun a ses activités.
- *Solution* : `passTime` fixe les étapes (le bâtiment peut se salir, puis `runActivities()`, puis la gestion des bonhommes de neige). Seule `runActivities()` est abstraite, et chaque bâtiment la remplit.
- *Remarque* : `ClockTower`, `SantaHouse` et `Reserve` sont vide, car ils n'ont pas d'activité.

**Itérateur** : `Colony implements Iterable<Pack>`.
- *Solution* : on parcourt les meutes avec `for (Pack pack : colony)` sans montrer la liste interne.

### 5. Structures de données et algorithmes

- Les collections ont été choisies selon l'usage de chaque donnée. Les membres d'une meute sont dans une `ArrayList` : l'ordre est stable et les parcours sont linéaires.
- `Colony` implémente `Iterable<Pack>`, ce qui permet d'écrire `for (Pack pack : colony)` sans exposer sa structure interne.
- Le tri `Pack.sortByStrength` est écrit à la main (tri par insertion). Une meute compte au plus 12 loups : la lenteur d'un tri par insertion sur de petites listes ne se voit pas.
- `Colony.pickOne` est une méthode générique : elle tire un élément au hasard dans une liste de n'importe quel type, sans réécrire le tirage pour chaque type.

### 6. Règles du TD4

Voir le manuel d'utilisation, partie « Les loups-garous », pour toutes les règles les concernant : couple α, domination, soumission, hurlements, reproduction.

### 7. Gestion des erreurs

Nous avons créé 6 exceptions métier dans `northpole.model.exceptions`. Elles héritent toutes de `RuntimeException` : ce sont des erreurs normales dans une partie (un bâtiment plein, un personnage interdit), pas des pannes du programme.

| Exception | Cas |
|---|---|
| `BuildingIsFullException` | le bâtiment est plein |
| `CharacterNotAllowedException` | ce type de personnage n'est pas accepté dans ce bâtiment |
| `CharacterAlreadyExistsException` | le personnage est déjà dans le bâtiment |
| `CharacterNotFoundException` | le personnage n'est pas dans le bâtiment |
| `BuildingIsOccupiedException` | on veut entretenir un bâtiment qui n'est pas vide |
| `BuildingAlreadyCleanException` | on veut entretenir un bâtiment déjà propre |

Le choix d'exceptions non vérifiées évite d'écrire `throws` dans toutes les méthodes intermédiaires.

### 8. Tests et qualité

- Les tests sont écrits avec JUnit 5 (269 tests) et lancés par Maven avec `mvn verify`, qui génère aussi le rapport de couverture JaCoCo.
- Les tests sont dans `src/test/java/northpole`, avec la même organisation en dossiers que le code.
- Le `Random` donné de l'extérieur permet des tests qui donnent toujours le même résultat.
- Une intégration continue GitHub Actions (`.github/workflows/ci.yml`) lance les tests sur chaque pull request, pour vérifier que le projet compile et que les tests passent avant la fusion.

### 9. Équilibrage de la simulation

Le joueur choisit une difficulté au lancement. Seul le seuil de victoire change : plus de 1070 de magie en facile, 1070 en moyen, 1105 en difficile. La défaite est la même pour tous : magie sous 700.

La magie de départ est d'environ 1000 (18 personnages à 50, plus les gains du premier tour). Nous avons réglé les seuils avec des parties où le joueur ne fait rien, avec un modèle de simulation pour estimer un joueur actif, et avec des parties réelles pour vérifier. Les mesures ont conduit à trois réglages :
- la perte de magie due à la faim est passée de 10 à 5 points par tour ;
- un bébé naît avec 0 de magie, sinon une grosse portée donnait la victoire dès le premier tour ;
- une meute ne dépasse pas 12 loups pour les naissances.