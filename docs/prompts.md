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
| Correction de bugs | Comment corriger ce bug ? | Explication de la cause du bug et piste de correction. | Corriger nous-mêmes en comprenant l'erreur. |
| Conflits Git | Comment régler ce conflit Git ? | Explication du conflit et des commandes pour le résoudre. | Fusionner le travail de chacun sans perdre de code. |
| Tests existants | Quels tests sont implémentés pour la fonction suivante… ? | Liste des tests qui couvrent la fonction et des cas non testés. | Savoir quels tests ajouter. |
| Test en échec | Pourquoi ce test ne passe-t-il toujours pas ? | Explication de la différence entre le résultat attendu et le résultat obtenu. | Corriger le code ou le test. |
| Apprentissage | Comment implémenter cette fonction… ? Ne me donne pas le code fait. | Étapes et notions à utiliser, sans le code complet. | Écrire le code nous-mêmes et pouvoir l'expliquer. |
| Priorités | Liste-moi le plus important à corriger. | Corrections classées selon le barème et le temps nécessaire (bug du couple α, Javadoc, intégration continue, type scellé…). | Organiser la dernière journée. |
| Vérification finale | Est-ce que le code remplit bien la demande du projet ? | Comparaison du code avec les règles des TD3 et TD4. | Repérer les règles manquantes. |
| Manques | Que nous manque-t-il pour le projet ? | Liste des livrables et des points du barème encore absents. | Compléter le rendu. |
| Consignes | Le projet suit-il bien les consignes ? | Vérification des livrables et du barème du sujet. | Éviter d'oublier un élément obligatoire. |
| Nommage en anglais | Traduis le code et les classes en anglais pour respecter la convention de nommage exigée. | Traduction appliquée : Traduction faite sauf pour la documentation. | Garder un code que toute l'équipe peut expliquer à l'oral. |