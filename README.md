# Village du Père Noël et colonie de lycanthropes

Projet de Qualité de développement (IUT, S3) : simulation en Java
- du **village du Père Noël** (TD3) ;
- d'une **colonie de lycanthropes** (TD4).

## Lancer l'application

Prérequis : Java 21 (ou plus) et Maven.

Dans IntelliJ ou VS Code : ouvrir le projet, puis lancer la classe `santavillage.Main`.

En ligne de commande :

```bash
mvn compile
mvn exec:java -Dexec.mainClass=santavillage.Main
```

Au démarrage, choisir :
- `1` : le village du Père Noël (le joueur dirige le Père Noël avec un menu) ;
- `2` : la colonie de lycanthropes (Entrée pour passer au tour suivant).

Le détail des menus et des scénarios est dans le manuel d'utilisation (`docs/manuel-utilisation.md`).

## Tests et documentation

```bash
mvn test               # lance les tests JUnit
mvn verify             # tests + rapport de couverture JaCoCo (target/site/jacoco/index.html)
mvn javadoc:javadoc    # documentation Javadoc (target/site/apidocs/index.html)
```

L'intégration continue (GitHub Actions, `.github/workflows/ci.yml`) lance les tests à chaque push.

## Organisation du code

| Paquetage | Contenu |
|---|---|
| `santavillage` | `Main` : point d'entrée |
| `santavillage.controller` | Simulation du village, menu, création du village, simulation de la colonie |
| `santavillage.exception` | Exceptions des bâtiments et du village |
| `santavillage.model.character` | Personnages, interfaces de comportement, fabrique, comparateur |
| `santavillage.model.building` | Bâtiments et stock générique |
| `santavillage.model.village` | Village, Père Noël, horloge |
| `santavillage.model.werewolf` | Meute, couple α, hurlements, colonie |
| `santavillage.model.enums` | Énumérations (sexe, nourriture, rang...) |
| `santavillage.util` | Tri par insertion |

La conception (diagrammes UML) est décrite dans la spécification (`docs/specification.md`).

## Équipe

| Membre | Issues |
|---|---|
| Imen | Projet Maven et intégration continue, personnages du village, README |
| Aymen | Bâtiments ; village, Père Noël et horloge ; spécification et manuel |
| Rayan | Colonie de lycanthropes ; simulation du village et menu |

# Historique des prompts IA

## Pendant le développement

- Comment corriger ce bug ?
- Comment régler ce conflit git ?
- Quels tests sont implémentés pour la fonction suivante ..
- Liste-moi le plus important à corriger
- Répartis les tâches et construit les issues.
- Pourquoi ce test ne passe-t-il toujours pas ?
- Comment implémenter cette fonction … ? Ne me donne pas le code fait.

## Utilisés à la fin du projet

- Est ce que le code remplit bien la demande du projet ?
- Que nous manque-t-il au projet ?
- Le projet suit il bien les consignes ?
- Traduit le code et les classes en anglais pour respecter la convention de nommage exigé.
- Comment généré la documentation JavaDoc avec maven ? 
