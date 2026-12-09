# Village du Père Noël et colonie de lycanthropes

Projet de Qualité de développement (IUT, S3) : simulation en Java
- du **village du Père Noël** (TD3) ;
- d'une **colonie de lycanthropes** (TD4).

## Lancer l'application

Prérequis : Java 21 (ou plus) et Maven.

Dans IntelliJ ou VS Code : ouvrir le projet, puis lancer la classe `villageperenoel.Main`.

En ligne de commande :

```bash
mvn compile
mvn exec:java -Dexec.mainClass=villageperenoel.Main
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
| `villageperenoel` | `Main` : point d'entrée |
| `villageperenoel.controleur` | Simulation du village, menu, création du village, simulation de la colonie |
| `villageperenoel.exception` | Exceptions des bâtiments et du village |
| `villageperenoel.modele.personnage` | Personnages, interfaces de comportement, fabrique, comparateur |
| `villageperenoel.modele.batiment` | Bâtiments et stock générique |
| `villageperenoel.modele.village` | Village, Père Noël, horloge |
| `villageperenoel.modele.lycanthrope` | Meute, couple α, hurlements, colonie |
| `villageperenoel.modele.enums` | Énumérations (sexe, nourriture, rang...) |
| `villageperenoel.outils` | Tri par insertion |

La conception (diagrammes UML) est décrite dans la spécification (`docs/specification.md`).

## Équipe

| Membre | Issues |
|---|---|
| Imen | Projet Maven et intégration continue, personnages du village, README |
| Aymen | Bâtiments ; village, Père Noël et horloge ; spécification et manuel |
| Rayan | Colonie de lycanthropes ; simulation du village et menu |
