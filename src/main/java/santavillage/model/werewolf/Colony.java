package santavillage.model.werewolf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;

import santavillage.model.enums.Rank;
import santavillage.model.enums.Sex;
import santavillage.model.enums.HowlType;
import santavillage.model.character.Werewolf;

/**
 * Colonie de lycanthropes : ensemble de meutes proches et de lycanthropes solitaires
 * Gère l'aspect temporel de la colonie (un appel à playOneTurn = un intervalle de temps)
 */
public class Colony {
    /** Tous les 5 tours, pour que les meutes ne grossissent pas trop vite */
    public static final int MATING_SEASON_PERIOD = 5;
    /** Chances en % par tour : faibles pour qu'il ne se passe que quelques événements à chaque tour */
    private static final int AGING_CHANCE = 10;
    private static final int HUMAN_CHANCE = 5;
    private static final int SCATTER_CHANCE = 10;

    private final ArrayList<Pack> packs;
    /** LinkedList : on ajoute et on retire souvent des solitaires */
    private final LinkedList<Werewolf> loners;
    private final Random random;
    private int turn;

    /**
     * Constructeur : la colonie est vide
     *
     * @param random générateur aléatoire
     */
    public Colony(Random random) {
        this.packs = new ArrayList<Pack>();
        this.loners = new LinkedList<Werewolf>();
        this.random = random;
        this.turn = 0;
    }

    /**
     * @param pack meute ajoutée à la colonie
     */
    public void addPack(Pack pack) {
        this.packs.add(pack);
    }

    /**
     * @param werewolf lycanthrope solitaire ajouté à la colonie
     */
    public void addLoner(Werewolf werewolf) {
        this.loners.add(werewolf);
    }

    /**
     * Affiche les lycanthropes de toutes les meutes, puis les solitaires
     */
    public void displayWerewolves() {
        for (Pack pack : this.packs) {
            pack.display();
        }
        System.out.println("=== Solitaires (" + this.loners.size() + ") ===");
        for (Werewolf werewolf : this.loners) {
            System.out.println("  " + werewolf);
        }
    }

    /**
     * Un intervalle de temps dans la colonie
     */
    public void playOneTurn() {
        this.turn = this.turn + 1;
        this.createPackIfPossible();
        if (this.isMatingSeason()) {
            System.out.println("C'est la saison des amours !");
            for (Pack pack : this.packs) {
                pack.startReproduction(this.random);
            }
        }
        this.evolveHierarchies();
        this.ageMembers();
        this.generateHowls();
        this.turnIntoHumans();
        this.scatterOmegas();
    }

    /**
     * @return vrai si la saison des amours est arrivée
     */
    public boolean isMatingSeason() {
        return this.turn % MATING_SEASON_PERIOD == 0;
    }

    /**
     * Un hurlement est perçu par tous les lycanthropes de la colonie
     *
     * @param howl hurlement diffusé
     */
    public void broadcast(Howl howl) {
        for (Werewolf werewolf : this.getWerewolves()) {
            werewolf.hear(howl);
        }
    }

    /**
     * Une nouvelle meute est fondée dès qu'il y a au moins
     * un mâle et une femelle solitaires réunis
     */
    public void createPackIfPossible() {
        boolean foundMale = false;
        boolean foundFemale = false;
        for (Werewolf werewolf : this.loners) {
            if (werewolf.getSex() == Sex.MALE) {
                foundMale = true;
            } else {
                foundFemale = true;
            }
        }
        if (!foundMale || !foundFemale) {
            return;
        }
        Pack pack = new Pack("Meute " + (this.packs.size() + 1));
        for (Werewolf werewolf : this.loners) {
            pack.add(werewolf);
        }
        this.loners.clear();
        pack.createHierarchy();
        this.packs.add(pack);
        System.out.println("Une nouvelle meute est fondée : " + pack.getName());
    }

    /**
     * Fait évoluer naturellement la hiérarchie des meutes : une tentative
     * de domination entre deux membres du même sexe, puis baisse des rangs et ω
     */
    private void evolveHierarchies() {
        for (Pack pack : this.packs) {
            pack.reformAlphaCouple();
            ArrayList<Werewolf> members = pack.getMembers();
            if (members.size() >= 2) {
                Werewolf aggressor = members.get(this.random.nextInt(members.size()));
                Werewolf target = members.get(this.random.nextInt(members.size()));
                if (aggressor != target && aggressor.getSex() == target.getSex()) {
                    pack.attemptDomination(aggressor, target);
                }
            }
            pack.decreaseRanks();
            pack.declareOmegas();
        }
    }

    /**
     * Fait vieillir certains lycanthropes
     */
    private void ageMembers() {
        for (Werewolf werewolf : this.getWerewolves()) {
            if (this.random.nextInt(100) < AGING_CHANCE) {
                werewolf.age();
            }
        }
    }

    /**
     * Génère un hurlement d'appartenance aléatoire, entendu par toute la colonie
     */
    private void generateHowls() {
        ArrayList<Werewolf> all = this.getWerewolves();
        if (all.isEmpty()) {
            return;
        }
        Werewolf howler = all.get(this.random.nextInt(all.size()));
        if (!howler.isLoner()) {
            this.broadcast(howler.howl(HowlType.BELONGING));
        }
    }

    /**
     * Transforme quelques lycanthropes en humains (certains quittent la colonie)
     */
    private void turnIntoHumans() {
        for (Werewolf werewolf : this.getWerewolves()) {
            if (this.random.nextInt(100) < HUMAN_CHANCE) {
                werewolf.turnIntoHuman(this.random);
            }
        }
        Iterator<Werewolf> iter = this.loners.iterator();
        while (iter.hasNext()) {
            if (!iter.next().isAlive()) {
                iter.remove();
            }
        }
    }

    /**
     * De temps en temps, des ω se dispersent et deviennent solitaires
     */
    private void scatterOmegas() {
        for (Pack pack : this.packs) {
            ArrayList<Werewolf> leavers = new ArrayList<Werewolf>();
            for (Werewolf werewolf : pack.getMembers()) {
                if (werewolf.getRank() == Rank.OMEGA && this.random.nextInt(100) < SCATTER_CHANCE) {
                    leavers.add(werewolf);
                }
            }
            for (Werewolf werewolf : leavers) {
                werewolf.leavePack();
                this.loners.add(werewolf);
                System.out.println(werewolf.getName() + " quitte sa meute et devient solitaire.");
            }
        }
    }

    /**
     * @return tous les lycanthropes (des meutes et solitaires)
     */
    public ArrayList<Werewolf> getWerewolves() {
        ArrayList<Werewolf> all = new ArrayList<Werewolf>();
        for (Pack pack : this.packs) {
            all.addAll(pack.getMembers());
        }
        all.addAll(this.loners);
        return all;
    }

    public ArrayList<Pack> getPacks() { return this.packs; }
    public LinkedList<Werewolf> getLoners() { return this.loners; }
    public int getTurn() { return this.turn; }
}
