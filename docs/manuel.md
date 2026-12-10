# Manuel du village du Père Noël et de la colonie de lycanthropes

## 1. Le jeu en bref

Tu diriges le Père Noël (`SantaClaus`, unique) dans son village (`SantaVillage`). Le village contient des bâtiments, et chaque bâtiment contient des personnages. Le temps passe tout seul : les personnages ont faim et se fatiguent, les bâtiments se salissent, des événements aléatoires arrivent. À chaque intervalle de temps, le joueur n'a qu'un nombre limité d'actions.

- **Victoire** : le niveau total de magie de Noël du village dépasse un seuil qui dépend de la difficulté choisie au lancement : 1100 en facile, 1250 en moyen, 1350 en difficile. La tournée du Père Noël est alors lancée.
- **Défaite** : ce niveau total tombe sous 700, quelle que soit la difficulté.
- La magie totale est calculée par la tour de l'horloge, en additionnant la magie de tous les personnages présents dans les bâtiments.

## 2. Les personnages

### 2.1 Ce que tous les personnages ont et font

| Caractéristiques | Actions |
| --- | --- |
| nom, sexe, âge | émettre un son, se déplacer |
| indicateur de faim | se restaurer (impossible en se reposant) |
| indicateur de fatigue (repos ou activité) | se reposer ou se remettre en activité |
| indicateur de magie de Noël | augmenter ou baisser sa magie de Noël |

Se déplacer augmente la faim et la fatigue. Un personnage qui se repose ne bouge pas et ne mange pas. Chaque activité qui lui est propre augmente sa magie de Noël.

### 2.2 Les activités (capacités)

| Capacité | Interface | Ce que ça permet | Qui l'a |
| --- | --- | --- | --- |
| Travailler | `Worker` | travailler | lutin, elfe postier, fée de Noël |
| Se divertir | `Entertainable` | se divertir | lutin, enfant visiteur |
| Être fantastique | `FantasticBeing` | se comporter en être fantastique | lutin, fée de Noël, loup-garou, bonhomme de neige, esprit du Nord |

### 2.3 Les humanoïdes

| Personnage | Capacités | À savoir |
| --- | --- | --- |
| Lutin (`Elf`) | travailler, se divertir, fantastique | peut devenir temporairement **lutin farceur** et faire des farces : lait magique, soupe au bas, papier toilette roulé, yeux remuants, tyrolienne |
| Elfe postier (`PostmanElf`) | travailler | travaille au bureau de poste |
| Fée de Noël (`ChristmasFairy`) | travailler, fantastique |  |
| Enfant visiteur (`VisitingChild`) | se divertir | se divertit partout où il va ; sa magie de Noël **compte double** |

### 2.4 Les créatures

| Créature | Capacités | À savoir |
| --- | --- | --- |
| Renne (`Reindeer`) | aucune | ne travaille pas, ne se divertit pas, n'est pas fantastique |
| Loup-garou (`Werewolf`) | fantastique | vit en meute et en colonie (section 5) ; se comporter en être fantastique rapporte 20 points de magie |
| Bonhomme de neige vivant (`LivingSnowman`) | fantastique | **fond** s'il reste trop longtemps en intérieur (3 tours dans un bâtiment fermé) et disparaît ; 20 points de magie en comportement fantastique |
| Esprit du Nord (`NorthSpirit`) | fantastique |  |

### 2.5 La nourriture

Tous les personnages peuvent manger : biscuits, chocolat chaud, guimauves, gruau d'avoine et friandises (sucre d'orge, bonbons). Chaque sorte a une valeur nutritive qui fait baisser la faim, sans passer sous zéro. La nourriture est stockée dans les réserves, en quantités limitées, et distribuée à la confiserie.

### 2.6 Les événements entre personnages

- **Farces** : les farces perçues augmentent légèrement la magie des humanoïdes qui ne travaillent pas, et baissent légèrement celle des créatures. Elles sont en quantité illimitée.
- **Rencontres funèbres** : des créatures dévorent des humanoïdes, surtout ceux qui se reposent, moins ceux qui sont bruyants, et surtout les loups-garous, qui peuvent aller aux mêmes endroits qu'eux sous condition. Les humanoïdes témoins perdent alors beaucoup de magie de Noël.

## 3. Les bâtiments

Chaque bâtiment a une superficie, une capacité, un degré de propreté (`GOOD`, `CORRECT`, `BAD`) et la liste de ses occupants. Il refuse un personnage quand il est plein, quand le personnage y est déjà ou quand son type n'est pas accepté. Tant qu'un personnage est dedans, il y fait automatiquement l'activité du lieu.

| Bâtiment | Qui peut entrer | Ce qui s'y passe | À savoir |
| --- | --- | --- | --- |
| Maison du Père Noël (`SantaHouse`) | personne | rien | unique |
| Tour de l'horloge (`ClockTower`) | personne | calcule la magie totale du village, donne l'heure | unique |
| Chalet dortoir (`Cabin`) | humanoïdes, tous du même sexe | repos | fermé ; une fois vide, il accepte de nouveau les deux sexes |
| Enclos (`Enclosure`) | créatures d'un seul type à la fois | repos | certains sont ouverts |
| Confiserie (`CandyShop`) | tous les personnages | se restaurer | sert la nourriture d'une réserve |
| Atelier de fabrication (`Workshop`) | lutins, fées de Noël | travail | interdit aux créatures |
| Bureau de poste (`PostOffice`) | elfes postiers | travail | interdit aux créatures |
| École de magie (`MagicSchool`) | êtres fantastiques | comportement fantastique |  |
| Boutique de jouets (`ToyShop`) | humanoïdes qui se divertissent (lutins, enfants) | divertissement | interdite aux créatures |
| Aire de jeux (`Playground`) | personnages qui se divertissent ou êtres fantastiques | divertissement et comportement fantastique | toujours ouverte ; se salit souvent |
| Réserve (`Reserve`) | personne | stocke la nourriture | quantités limitées ; n'a pas besoin d'entretien |

**Propreté.** Avec le temps, un bâtiment se salit d'un cran à la fois (`GOOD`, puis `CORRECT`, puis `BAD`). On ne peut l'entretenir que s'il est **sale et vide** : le nettoyage le remet à `GOOD`.

**Ouvert et fermé.** L'aire de jeux est toujours ouverte, certains enclos le sont. Cela compte pour les bonshommes de neige : dans un bâtiment fermé, ils fondent.

## 4. Qui peut aller où

| Personnage | Dortoir | Enclos | Confiserie | Atelier | Poste | École de magie | Boutique | Aire de jeux |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Lutin | oui | non | oui | oui | non | oui | oui | oui |
| Elfe postier | oui | non | oui | non | oui | non | non | non |
| Fée de Noël | oui | non | oui | oui | non | oui | non | oui |
| Enfant visiteur | oui | non | oui | non | non | non | oui | oui |
| Renne | non | oui | oui | non | non | non | non | non |
| Loup-garou | non | oui | oui | non | non | oui | non | oui |
| Bonhomme de neige | non | oui | oui | non | non | oui | non | oui |
| Esprit du Nord | non | oui | oui | non | non | oui | non | oui |

La maison du Père Noël, la tour de l'horloge et la réserve n'accueillent personne. Au dortoir, tous les occupants ont le même sexe ; dans un enclos, une seule espèce à la fois.

## 5. Les loups-garous

### 5.1 Les rôles

| Rôle | Comment on l'obtient | Ce qu'il peut faire | Ce qu'il risque |
| --- | --- | --- | --- |
| Mâle α | le mâle adulte le plus fort à la création de la meute, ou celui qui bat l'ancien mâle α | dirige la meute, forme le couple α, se reproduit | peut être défié par n'importe quel mâle adulte |
| Femelle α | la femelle adulte la plus forte à la création ; quand le couple est remplacé, la femelle adulte de plus haut niveau (ça peut être l'ancienne) | se reproduit | ne peut jamais être dominée ; si elle perd sa place, elle prend le rang de son ancien conjoint |
| Rangs β, γ, δ… | donnés d'après la force : un nouveau rang s'ouvre quand un loup est de plus de 10 points moins fort que le plus fort du rang courant | dominer ou tenter de dominer | perdre un rang si son facteur de domination passe sous -2 (sauf s'il est le dernier de son sexe à ce rang) |
| ω (oméga) | adulte plus faible que la moyenne du groupe, ou déclaré ω | souffre-douleur de la meute | sa domination réussit toujours ; 10 % de chances par tour de quitter la meute et de devenir solitaire |
| Jeune | né de la portée du couple α | grandir (jeune, adulte, vieux) | ne peut pas attaquer, ne peut être ni α ni ω |
| Challenger | mâle adulte qui s'attaque au mâle α | s'il gagne, il devient mâle α | s'il perd, 30 % de chances de quitter la meute |
| Solitaire | loup sans meute, sans rang (rang -) | fonder une nouvelle meute avec d'autres solitaires | ne peut pas être ω ; le Père Noël peut le déplacer seul |

Tous les rangs n'ont pas à être occupés : une meute peut n'avoir que des α, des β et un ω. Les rangs se comparent dans l'ordre de l'alphabet grec.

### 5.2 Force, impétuosité et niveau

- **Force** : fixe pour toute la vie du loup.
- **Impétuosité** : un loup impétueux ose attaquer plus fort que lui. Il peut tenter une domination si la force de la cible ne dépasse pas sa propre force plus son impétuosité.
- **Facteur de domination** : dominations exercées moins dominations subies.
- **Niveau** : bonus de la catégorie d'âge, plus la force, plus le facteur de domination, plus deux fois les points du rang (α vaut 24 points, β 23, et ainsi de suite jusqu'à ω qui vaut 1 ; pas de rang vaut 0).

### 5.3 La meute

- Les loups vivent en meute, selon une hiérarchie stricte dirigée par le couple α.
- Une meute naît quand des solitaires comptent au moins un mâle adulte et une femelle adulte. Le sujet précise : réunis dans un endroit où il n'y a pas déjà une meute.
- À la création, les loups sont classés par force. Le mâle et la femelle adultes les plus forts forment le couple α, les adultes plus faibles que la moyenne sont ω, et les autres reçoivent β, γ, δ… selon les écarts de force.
- Quand un partenaire du couple α disparaît, la meute reforme un couple autour du mâle adulte le plus fort, à condition qu'elle ait une femelle adulte.

### 5.4 Dominer et se soumettre

1. **Qui attaque** : seulement un adulte. Il ne peut pas s'attaquer lui-même, ni la femelle α, ni une cible trop forte pour lui. Seul un mâle peut attaquer le mâle α.
2. **Résultat** : la domination réussit si le niveau de l'agresseur dépasse celui de la cible, ou si la cible est ω. Les deux loups échangent alors leurs rangs ; l'agresseur gagne une domination exercée et la cible une domination subie.
3. **Échec** : l'agresseur gagne une domination subie.
4. **Mâle α battu** : l'agresseur devient mâle α et un nouveau couple se forme (voir le tableau des rôles).
5. **Perte naturelle de rang** : un loup dont le facteur de domination est sous -2 descend d'un rang et son facteur repart à zéro. Cela ne s'applique ni aux α, ni aux ω, ni au dernier loup de son sexe à ce rang.

### 5.5 La reproduction

- Seul le couple α se reproduit, et seulement pendant la **saison des amours** : les 3 premiers tours de chaque année de 10 tours. À chaque tour de saison, une meute a une chance sur quatre d'avoir une portée, à condition de compter moins de 12 loups : au-delà, elle n'a plus de nouvelles naissances.
- Une portée compte de **1 à 7** petits, de sexe aléatoire, âgés de 1 an, de force comprise entre 10 et 30, nommés Bebe A, Bebe B, etc.
- Les petits ont le rang γ, ou β si la meute n'a pas encore de β. Ils sont aussi accueillis dans l'enclos ; si l'enclos est plein, le petit est refusé et retiré de la meute.

### 5.6 Les hurlements

- Il y a quatre types : appartenance à la meute, domination, soumission, agressivité. Un hurlement s'entend de n'importe où.
- Hurlement d'appartenance : les autres membres de la meute répondent par le même type, sans que ces réponses en déclenchent d'autres. Les autres meutes peuvent répondre par leur propre hurlement de meute.
- La soumission répond à une expression de domination ; l'agressivité répond à une domination ou vise un ω.
- Un loup qui se repose ne peut ni hurler ni entendre.
- À chaque tour, un hurlement a 40 % de chances d'avoir lieu : un loup capable de hurler est tiré au hasard, avec un type au hasard.

### 5.7 La transformation en humain

À chaque tour, chaque loup a 2 % de chances de se transformer en humain. La chance de **quitter définitivement** la meute et l'enclos (ce qui équivaut à la mort du loup) dépend de son niveau :

| Niveau | Chance de partir |
| --- | --- |
| moins de 50 | 80 % |
| de 50 à 99 | 50 % |
| de 100 à 149 | 20 % |
| 150 et plus | 0 % |

Sinon, le loup reste parmi les siens. Le départ d'un α peut bouleverser la meute.

### 5.8 Un tour de la colonie

Une colonie regroupe les meutes d'un même enclos. À chaque tour, dans cet ordre :

1. **Fonder une meute** si les solitaires comptent un mâle adulte et une femelle adulte.
2. **Naissances**, pendant la saison des amours seulement, et seulement dans les meutes de moins de 12 loups.
3. **Évolution de la hiérarchie** : dans chaque meute, un loup tiré au hasard tente de dominer un autre ; les rangs descendent naturellement ; les ω peuvent partir.
4. **Vieillissement** : chaque loup a 5 % de chances de grandir d'une catégorie.
5. **Hurlements.**
6. **Transformations en humain.**

Ensuite, la colonie reforme les couples α incomplets et supprime les meutes vides.

## 6. Jouer

### 6.1 La difficulté

Au lancement, le joueur choisit la difficulté : 1 pour facile, 2 pour moyen, 3 pour difficile (tout autre choix donne moyen). Elle ne change que la magie de Noël nécessaire pour gagner :

| Difficulté | Magie totale pour gagner |
| --- | --- |
| Facile | plus de 1100 |
| Moyen | plus de 1250 |
| Difficile | plus de 1350 |

Le seuil de défaite (moins de 700) est le même pour les trois. La magie totale et ces seuils sont affichés pendant la partie.

### 6.2 Les actions du Père Noël

Le joueur choisit dans un menu, avec un nombre d'actions limité à chaque intervalle de temps :

1. **Examiner un bâtiment** : affiche ses caractéristiques et celles de ses personnages.
2. **Demander l'entretien d'un bâtiment** : possible seulement s'il est sale et vide.
3. **Transférer un personnage** d'un bâtiment à un autre : refusé si le bâtiment d'arrivée est plein ou n'accepte pas ce personnage (voir la section 4).

### 6.3 Ce que la simulation fait toute seule

- Elle affame et fatigue des personnages au hasard.
- Elle salit des bâtiments au hasard.
- Elle augmente au hasard les stocks de nourriture des réserves.
- Elle fait émettre des sons à certains personnages.
- Elle déclenche des rencontres funèbres.
- Elle fait vivre la colonie de loups-garous (section 5.8).

### 6.4 Conseils,

- Garde les loups-garous en enclos : ils croisent les humanoïdes à la confiserie, à l'école de magie et à l'aire de jeux.
- Place les bonshommes de neige dans un bâtiment ouvert (aire de jeux ou enclos ouvert) : en bâtiment fermé, ils fondent en 3 tours.
- Nettoie les bâtiments sales dès qu'ils sont vides, car l'entretien est impossible tant que quelqu'un s'y trouve.
- Fais passer les personnages affamés par la confiserie, et fais travailler ou jouer les autres : chaque activité rapporte de la magie de Noël.

## 7. Paramètres du jeu

Valeurs lues dans le code au moment de la rédaction ; elles se règlent pendant l'équilibrage de la simulation.

| Paramètre | Valeur | Où |
| --- | --- | --- |
| Durée d'une année | 10 tours | `Colony` |
| Durée de la saison des amours | 3 tours | `Colony` |
| Chance de portée par tour de saison | 25 % | `Colony` |
| Taille de meute au-delà de laquelle il n'y a plus de naissances | 12 loups | `Colony` |
| Chance de vieillir | 5 % | `Colony` |
| Chance de hurlement | 40 % | `Colony` |
| Chance de transformation en humain | 2 % | `Colony` |
| Chance qu'un challenger battu parte | 30 % | `Colony` |
| Chance qu'un ω parte | 10 % | `Colony` |
| Taille d'une portée | 1 à 7 | `Couple` |
| Force d'un petit | 10 à 30 | `Couple` |
| Écart de force qui ouvre un rang | 10 | `Pack` |
| Seuil de perte de rang | facteur de domination sous -2 | `Pack` |
| Paliers de niveau (chance de partir) | 50, 100, 150 (80 %, 50 %, 20 %, 0 %) | `Werewolf` |
| Poids du rang dans le niveau | 2 | `Werewolf` |
| Tours avant la fonte d'un bonhomme de neige | 3 | `LivingSnowman` |
| Chance de salissure par tour | 20 %| `Building` |
| Seuil de victoire | 1100 (facile), 1250 (moyen), 1350 (difficile) | `Difficulty` |
| Seuil de défaite | 700 | `SantaVillage` |


