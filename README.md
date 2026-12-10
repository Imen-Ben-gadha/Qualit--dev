# Village du Père Noël et colonie de lycanthropes

Projet de Qualité de développement (IUT, S3) : simulation en Java
- du **village du Père Noël** (TD3) ;
- d'une **colonie de lycanthropes** (TD4).

- https://github.com/Imen-Ben-gadha/Qualit--dev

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

## JavaDoc
Javadoc : ouvrir [docs/javadoc/index.html].(docs/javadoc/index.html)


# Historique des prompts IA

[docs/prompts.md](docs/prompts.md).
