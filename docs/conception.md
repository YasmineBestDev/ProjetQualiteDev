## Conception 

### 1. Objectif:
Simulation d'un village du Père-Noël et d'une colonie de lycanthrope.

### 2. Architecture
Ability: Capacité des différentes créatures.  
Building: Les différents bâtiments présent dans la simulation.   
Character: Les différents types de personnages présent dans la simulation.  
Colony: Organisation des différentes meutes/ loups solitaires.  
Event: Différents évènements, le seul présent est rencontre funèbres ou des personnages peuvent se faire manger par les loups   
Exceptions: Les exceptions pour les différentes classes.   
Food: Gestions de la nourriture.   
Howl: Gestions des hurlements.  
Pack: Fonctionnement d'une meute de loup.   
Prank: Gestions du Lutin Farceur.  
Village: Caractéristique du village de noël.

### 3. Choix de conception
Nous avons utilisé des types scellés pour les personnages afin de garantir qu'aucun type inattendu n'existe.  
Nous avons aussi décidé d'implémenter Age et Sex sous forme d'enum afin d'avoir des comparaisons sûr et correspondant bien à la logique du sujet.

### 4. Modèle de conception

### 5. Structures de donnéess et algorithmes
Les collections ont été choisies selon l'usage de chaque donnée. Les membres d'une meute sont dans une ArrayList : l'ordre est stable et les parcours sont linéaires.  
Colony implémente Iterable<Pack> permettant d'écrire for (Pack pack : colony) sans exposer sa structure interne.

### 6. Règles du TD4
Voir le manuel sur la partie loup garou pour toutes les règles les concernants, notamment la soumission, le couple alpha, etc,...

### 7. Gestions des erreurs
Nous avons implémenté de nombreuses exceptions pour la classe Building dans les cas ou les personages ne sont pas autorisé ou alors n'existe pas mais aussi si l'on veut nettoyer un building existant, etc,...

### 8. Tests et qualité
Concernant les test nous avons décidé de leur créer un fichier. On a décidé d'écrire les test à l'aide de JUNIT 5 et en compilant les test avec maven. Nous utilisons aussi une CI sur github pour vérifier la compatibilité des PR. 

### 9. Equilibrage de la simulation
Nous avons décidé de créer 3 niveaux de difficultés permettant de s'adapter à tout le monde, les conditions pour gagner sont donc de dépasser un certain niveau de magie de noël, 1100 en facile, 1250 en moyen, 1350 en difficile. Et si par malheur la magie de noël s'effondre en dessous de 700 le joueur à alors perdu la partie. Après plusieurs test nous avons aussi ajuster le niveaux de magie gagné en fonction de la présence de tel personnages dans tel bâtiments pour une expérience plus ludique et agréable.



