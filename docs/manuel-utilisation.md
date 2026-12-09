# Manuel d'utilisation

## Lancer l'application

Dans IntelliJ ou VS Code : lancer la classe `villageperenoel.Main`.

En ligne de commande :

```bash
mvn compile
mvn exec:java -Dexec.mainClass=villageperenoel.Main
```

Au démarrage :

```
1. Village du Père Noël (TD3)
2. Colonie de lycanthropes (TD4)
Votre choix :
```

---

## Partie 1 : le village du Père Noël

### But du jeu
Faire monter la **magie de Noël totale** du village jusqu'au seuil de victoire (1120) pour lancer la
tournée du Père Noël. La partie est perdue si la magie descend à 280 ou moins, ou si la nuit de Noël
arrive (tour 24) sans assez de magie.

### Déroulement d'un tour
1. Des événements arrivent au hasard : les personnages ont faim et se fatiguent, des bâtiments se
   salissent, la réserve est réapprovisionnée, des lutins deviennent farceurs, des créatures peuvent
   dévorer des humanoïdes (rencontre funèbre).
2. Chaque personnage fait l'activité de son bâtiment : travailler à l'atelier, se reposer au chalet,
   manger à la confiserie, se divertir à la boutique ou à l'aire de jeux...
3. Le Père Noël (vous) dispose de **3 actions**. Les affichages (choix 1 à 4) sont gratuits.

```
--- Père Noël : 3 action(s) restante(s) ---
1. Afficher le village
2. Afficher tous les personnages
3. Classement des personnages par magie
4. Regarder la tour de l'horloge
5. Examiner un bâtiment (1 action)
6. Demander l'entretien d'un bâtiment (1 action)
7. Transférer un personnage (1 action)
0. Finir le tour
9. Quitter la partie
```

Les bâtiments sont numérotés ainsi : 1 Maison du Père Noël, 2 Tour de l'horloge, 3 Grande réserve,
4 Chalet des Sapins (mâles), 5 Chalet des Flocons (femelles), 6 Enclos des rennes, 7 Enclos des loups,
8 Parc enneigé, 9 Clairière boréale, 10 Confiserie, 11 Atelier des jouets, 12 Bureau de poste,
13 École de magie, 14 Boutique de jouets, 15 Aire de jeux.

### Scénario 1 : nourrir un personnage affamé
1. Taper `2` pour afficher les personnages et repérer celui qui a une faim élevée (par exemple `faim=70`).
2. Taper `7` (transférer), puis le numéro de son bâtiment, puis le numéro du personnage.
3. Choisir la **Confiserie** (`10`) comme bâtiment d'arrivée.
4. Au tour suivant, le personnage mange : sa faim baisse.

### Scénario 2 : faire reposer un personnage fatigué
1. Repérer un humanoïde avec une fatigue élevée (par exemple `fatigue=80`).
2. Taper `7`, choisir son bâtiment puis le personnage.
3. Choisir le **chalet de son sexe** : `4` (Chalet des Sapins) pour un mâle, `5` (Chalet des Flocons)
   pour une femelle. Un chalet du mauvais sexe refuse le personnage : le message « n'a pas le droit
   d'entrer » s'affiche et l'action n'est pas comptée.

### Scénario 3 : nettoyer un bâtiment sale
1. Quand le message « est sale » apparaît, taper `5` pour examiner le bâtiment : sa propreté est `MAUVAIS`.
2. Le bâtiment doit être **vide** : transférer ses personnages ailleurs (`7`).
3. Taper `6` et choisir le bâtiment : le message « est propre » s'affiche.

### Scénario 4 : éviter les rencontres funèbres
Les créatures peuvent dévorer les humanoïdes **du même bâtiment**, surtout s'ils se reposent ou font
du bruit. Éviter de laisser des humanoïdes avec une créature à l'école de magie, à l'aire de jeux ou à
la confiserie.

---

## Partie 2 : la colonie de lycanthropes

1. Choisir `2` au démarrage. La colonie s'affiche : la meute, son couple α et le rang de chaque
   lycanthrope (α, β, γ... ω), puis les solitaires.
2. Appuyer sur **Entrée** pour passer au tour suivant (15 tours au maximum), ou taper `q` pour quitter.
3. À chaque tour, on peut voir :
   - des tentatives de domination (hurlements de domination, de soumission ou d'agressivité) et des
     échanges de rangs ;
   - la saison des amours (tous les 5 tours) : le couple α a des louveteaux ;
   - des lycanthropes qui vieillissent, se transforment en humains ou deviennent solitaires ;
   - une nouvelle meute fondée quand un mâle et une femelle solitaires se retrouvent.

### Scénario 5 : observer un changement de couple α
Passer les tours avec Entrée jusqu'à voir « Nouveau Couple α ». Le mâle qui a dominé l'ancien mâle α
devient α, avec la femelle adulte de plus haut niveau.
