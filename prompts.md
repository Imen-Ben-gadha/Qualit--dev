# Sources et historique des prompts

## Sources utilisées

### Cours et sujets (Mickaël Martin Nevot, IUT Aix-Marseille)
- Sujet du projet « Projet V7.3.2 » (consignes, barème, livrables)
- TD3 « Java, cas pratique » (village du Père Noël)
- TD4 « Algorithmique avancée » (colonie de lycanthropes)
- CM « Programmation orientée objet » (héritage, classes abstraites, interfaces)
- CM « Java : exceptions » (exceptions vérifiées, try/catch, throws)
- CM « Java : polymorphisme » (redéfinition, instanceof et transtypage)
- CM « Java : thread » (Runnable, Thread, synchronized)
- CM « Java avancé » (généricité, collections, itérateurs)
- CM « Algorithmique avancée » (algorithmes de tri, complexité)
- CM « Génie logiciel » (modèles de conception, tests, intégration continue)

### Documentation technique
- Documentation officielle Java 21 (API `java.util` : `ArrayList`, `LinkedList`, `HashMap`, `Iterator`, `Comparator`, `Random`, `Scanner`)
- Documentation Apache Maven (structure `src/main/java`, `pom.xml`, plugin Javadoc)
- Documentation JUnit 5 (`@Test`, `@BeforeEach`, `assertThrows`)
- Documentation JaCoCo (rapport de couverture des tests)
- Documentation GitHub Actions (intégration continue) et GitHub Issues (gestion de projet)

## Historique des prompts (assistant IA)

| Tâche | Prompt (résumé) | Résultat | Utilité |
| --- | --- | --- | --- |
| Analyse du sujet | Regarder le dépôt GitHub et dire ce qu'il manque pour finir les TD3 et TD4. | Liste des éléments manquants par rapport au sujet. | Savoir par où commencer. |
| Simplification du code | Modifier le code pour reprendre les méthodes du cours, avec des méthodes simples à expliquer. | Code réécrit avec les notions des CM (héritage, interfaces, exceptions, collections). | Pouvoir expliquer chaque classe à l'oral. |
| Organisation de l'équipe | Répartir le travail entre les trois membres et préparer les GitHub Issues. | Huit issues, chacune assignée à un membre. | Gestion de projet et partage équitable des commits. |
| Nomenclature | Remettre tous les noms en français et organiser les dossiers en `src/main/java` sans dossier inutile. | Paquetages `villageperenoel.*`, structure Maven standard. | Projet lisible et conforme à Maven. |
| Notions du cours | À quoi servent `sealed` et `Comparable`, et où en parle-t-on dans le cours ? | Explication des deux notions et de leur place dans les CM. | Choisir les notions à utiliser et savoir les justifier. |
| Nettoyage | Enlever les commentaires inutiles et garder uniquement la Javadoc. | Code allégé, commentaires `//` supprimés. | Code plus lisible. |
| Diagrammes UML | Faire le diagramme UML du Père Noël et des loups-garous au format draw.io. | Diagrammes de classes générés à partir du code. | Documentation de conception. |
| Intégration continue | Expliquer ce qu'est l'intégration continue et comment l'ajouter. | Fichier `.github/workflows/ci.yml` (compilation et tests à chaque push). | Critère du barème (tests et intégration continue). |
| Clôture des issues | Donner les commentaires pour fermer chaque issue en la reliant aux commits. | Un commentaire par issue avec le numéro du commit. | Lier la gestion de projet au code. |
| Javadoc | Compléter la Javadoc en expliquant pourquoi on a choisi chaque valeur, en une phrase, et documenter les tests. | Une phrase de justification sur les constantes et les choix importants, une ligne par test. | Demande de l'enseignant pour la Javadoc. |
| Génération de la Javadoc | Comment générer la Javadoc avec Maven depuis VS Code ? | Commande `mvn clean javadoc:javadoc javadoc:test-javadoc`. | Livrable « documentation générée par la Javadoc ». |
| Commits | Découper les modifications en plusieurs commits. | Six commits thématiques au lieu d'un seul. | Historique Git plus clair. |
| Comparaison | Comparer notre projet à un autre projet et dire ce qu'on pourrait améliorer. | Ajout des `package-info.java`, du type scellé et de ce fichier ; pistes pour la suite. | Amélioration de la qualité avant le rendu. |

Les autres prompts utilisés par l'équipe pendant le développement sont listés dans le `README.md`, section « Historique des prompts IA ».
