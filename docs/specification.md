# Spécification fonctionnelle technique

Projet : simulation du **village du Père Noël** (TD3) et d'une **colonie de lycanthropes** (TD4).
Équipe : Imen, Aymen, Rayan.

---

## 1. Étude de conception

### 1.1 Besoins

**Village du Père Noël (TD3)**
- Gérer des humanoïdes (lutins, elfes postiers, fées de Noël, enfants visiteurs) et des créatures
  (rennes, lycanthropes, bonshommes de neige vivants, esprits du Nord), avec un nom, un sexe, un âge,
  une faim, une fatigue et une magie de Noël.
- Chaque personnage peut émettre un son, se déplacer, se restaurer (s'il ne se repose pas),
  se reposer ou se mettre en activité, et voir sa magie augmenter ou baisser.
- Gérer des bâtiments (superficie, capacité, propreté, personnages présents) qui n'acceptent que
  certains personnages et leur font faire une activité à chaque tour.
- Permettre à l'utilisateur de diriger le Père Noël avec un menu : examiner un bâtiment,
  demander son entretien, transférer un personnage, avec un nombre d'actions limité par tour.
- Faire évoluer le village au hasard (faim, fatigue, saleté, réserves, sons, farces, rencontres
  funèbres) ; gagner si la magie totale dépasse un seuil, perdre si elle devient trop faible.

**Colonie de lycanthropes (TD4)**
- Gérer des lycanthropes avec une catégorie d'âge, une force, un facteur de domination, un rang,
  un niveau, un facteur d'impétuosité et une meute (ou solitaires).
- Organiser les meutes (couple α, rangs β à ω), gérer la domination et la soumission,
  la reproduction, les solitaires, les hurlements et la transformation en humain.

### 1.2 Architecture des paquetages

| Paquetage | Rôle |
|---|---|
| `santavillage` | Point d'entrée (`Main`) |
| `controller` | Boucles de jeu (village et colonie), menu, création du village |
| `exception` | Exceptions vérifiées des bâtiments et du village |
| `model.character` | Hiérarchie des personnages, interfaces, fabrique, comparateur |
| `model.building` | Bâtiments, stock générique |
| `model.village` | Village, Père Noël, horloge |
| `model.werewolf` | Meute, couple α, hurlements, colonie |
| `model.enums` | Énumérations |
| `util` | Tri par insertion |

### 1.3 Diagrammes de classes UML

Les diagrammes complets (toutes les classes, attributs et méthodes) sont dans `docs/uml/` :
le fichier `diagramme-uml.drawio` (à ouvrir sur app.diagrams.net) et les images ci-dessous.

**Village du Père Noël (TD3)**

![Diagramme UML du village du Père Noël](uml/uml-pere-noel.svg)

**Colonie de lycanthropes (TD4)**

![Diagramme UML de la colonie de lycanthropes](uml/uml-loup-garou.svg)

### 1.4 Choix techniques (notions du cours)

| Notion | Où | Pourquoi |
|---|---|---|
| Héritage, classes abstraites | `GameCharacter`, `Humanoid`, `Creature`, `Building` | Le code commun est écrit une fois, chaque sous-classe complète les méthodes abstraites |
| Interfaces | `Worker`, `Entertainer`, `FantasticBeing` | Un même personnage peut avoir plusieurs comportements |
| Polymorphisme | `VisitingChild.increaseMagic()` | La magie d'un enfant compte double |
| Généricité | `Stock<T>`, `Sorting.insertionSort` | Code réutilisable pour n'importe quel type |
| Collections et itérateurs | `ArrayList`, `LinkedList` (solitaires), `HashMap` (stock), `Iterator` dans `Building` et `Colony` | Retirer des éléments pendant un parcours |
| Exceptions | `BuildingException` (et 3 sous-classes), `VillageException` | Signaler une action impossible, traitée par le menu |
| Modèles de conception | `Santa` (Singleton), `CharacterFactory` (Fabrique) | Un seul Père Noël ; création des personnages centralisée |
| Thread | `Clock` (`Runnable`, `synchronized`) | L'heure du village avance en parallèle du jeu |
| Algorithme de tri | `Sorting.insertionSort` avec `MagicComparator` et `LevelComparator` | Classement par magie et hiérarchie de meute ; tri stable en O(n²) |
| Tests | JUnit 5, JaCoCo | Vérifier chaque règle des TD |
| Convention de nommage | Tout le code (paquetages, classes, méthodes, attributs, constantes) | Identifiants en anglais, comme l'exige le sujet ; les textes affichés au joueur et la Javadoc restent en français |

---

## 2. Clôture du travail

### 2.1 Synthèse
L'application simule le village du Père Noël (menu, 3 actions par tour, 24 tours au maximum) et une
colonie de lycanthropes (15 tours). Elle est vérifiée par des tests JUnit et par l'intégration
continue GitHub Actions.

### 2.2 Bilan technique
- Toutes les fonctionnalités minimales des deux TD sont réalisées.
- Le code est découpé en paquetages (modèle, contrôleur, exceptions, outils) et documenté en Javadoc.

### 2.3 Problèmes rencontrés
- Sans limite de tours, la magie se stabilisait et la partie ne finissait jamais : ajout de la
  « nuit de Noël » (24 tours).
- Lors d'une domination, l'échange de rangs faisait descendre un α qui dominait un inférieur :
  l'échange n'a lieu que si la cible a un rang plus haut.
- Travail à plusieurs sur les mêmes fichiers : conflits Git, réglés en répartissant mieux les
  fichiers par issue.

### 2.4 Écarts avec les prévisions
- Interface en ligne de commande (pas d'interface graphique).
- Le TD3 et le TD4 sont deux simulations séparées, choisies au démarrage.

### 2.5 Mesures d'amélioration
- Ajouter une interface graphique (JavaFX ou Swing).
- Faire vivre les lycanthropes de la colonie dans les enclos du village.
- Sauvegarder une partie (sérialisation).
- Équilibrer plus finement les probabilités des événements.
