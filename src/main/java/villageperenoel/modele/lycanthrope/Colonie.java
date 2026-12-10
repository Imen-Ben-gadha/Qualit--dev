package villageperenoel.modele.lycanthrope;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;

import villageperenoel.modele.enums.Rang;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.TypeHurlement;
import villageperenoel.modele.personnage.Lycanthrope;

/**
 * Colonie de lycanthropes : ensemble de meutes proches et de lycanthropes solitaires
 * Gère l'aspect temporel de la colonie (un appel à jouerUnTour = un intervalle de temps)
 */
public class Colonie {
    /** Tous les 5 tours, pour que les meutes ne grossissent pas trop vite */
    public static final int PERIODE_SAISON_DES_AMOURS = 5;
    /** Chances en % par tour : faibles pour qu'il ne se passe que quelques événements à chaque tour */
    private static final int CHANCE_VIEILLIR = 10;
    private static final int CHANCE_HUMAIN = 5;
    private static final int CHANCE_DISPERSION = 10;

    private final ArrayList<Meute> meutes;
    /** LinkedList : on ajoute et on retire souvent des solitaires */
    private final LinkedList<Lycanthrope> solitaires;
    private final Random aleatoire;
    private int tour;

    /**
     * Constructeur : la colonie est vide
     *
     * @param aleatoire générateur aléatoire
     */
    public Colonie(Random aleatoire) {
        this.meutes = new ArrayList<Meute>();
        this.solitaires = new LinkedList<Lycanthrope>();
        this.aleatoire = aleatoire;
        this.tour = 0;
    }

    /**
     * @param meute meute ajoutée à la colonie
     */
    public void ajouterMeute(Meute meute) {
        this.meutes.add(meute);
    }

    /**
     * @param lycanthrope lycanthrope solitaire ajouté à la colonie
     */
    public void ajouterSolitaire(Lycanthrope lycanthrope) {
        this.solitaires.add(lycanthrope);
    }

    /**
     * Affiche les lycanthropes de toutes les meutes, puis les solitaires
     */
    public void afficherLycanthropes() {
        for (Meute meute : this.meutes) {
            meute.afficher();
        }
        System.out.println("=== Solitaires (" + this.solitaires.size() + ") ===");
        for (Lycanthrope lycanthrope : this.solitaires) {
            System.out.println("  " + lycanthrope);
        }
    }

    /**
     * Un intervalle de temps dans la colonie
     */
    public void jouerUnTour() {
        this.tour = this.tour + 1;
        this.creerMeuteSiPossible();
        if (this.estSaisonDesAmours()) {
            System.out.println("C'est la saison des amours !");
            for (Meute meute : this.meutes) {
                meute.lancerReproduction(this.aleatoire);
            }
        }
        this.faireEvoluerHierarchies();
        this.faireVieillir();
        this.genererHurlements();
        this.transformerEnHumains();
        this.disperserOmegas();
    }

    /**
     * @return vrai si la saison des amours est arrivée
     */
    public boolean estSaisonDesAmours() {
        return this.tour % PERIODE_SAISON_DES_AMOURS == 0;
    }

    /**
     * Un hurlement est perçu par tous les lycanthropes de la colonie
     *
     * @param hurlement hurlement diffusé
     */
    public void diffuser(Hurlement hurlement) {
        for (Lycanthrope lycanthrope : this.getLycanthropes()) {
            lycanthrope.entendre(hurlement);
        }
    }

    /**
     * Une nouvelle meute est fondée dès qu'il y a au moins
     * un mâle et une femelle solitaires réunis
     */
    public void creerMeuteSiPossible() {
        boolean maleTrouve = false;
        boolean femelleTrouvee = false;
        for (Lycanthrope lycanthrope : this.solitaires) {
            if (lycanthrope.getSexe() == Sexe.MALE) {
                maleTrouve = true;
            } else {
                femelleTrouvee = true;
            }
        }
        if (!maleTrouve || !femelleTrouvee) {
            return;
        }
        Meute meute = new Meute("Meute " + (this.meutes.size() + 1));
        for (Lycanthrope lycanthrope : this.solitaires) {
            meute.ajouter(lycanthrope);
        }
        this.solitaires.clear();
        meute.creerHierarchie();
        this.meutes.add(meute);
        System.out.println("Une nouvelle meute est fondée : " + meute.getNom());
    }

    /**
     * Fait évoluer naturellement la hiérarchie des meutes : une tentative
     * de domination entre deux membres du même sexe, puis baisse des rangs et ω
     */
    private void faireEvoluerHierarchies() {
        for (Meute meute : this.meutes) {
            meute.reformerCoupleAlpha();
            ArrayList<Lycanthrope> membres = meute.getMembres();
            if (membres.size() >= 2) {
                Lycanthrope agresseur = membres.get(this.aleatoire.nextInt(membres.size()));
                Lycanthrope cible = membres.get(this.aleatoire.nextInt(membres.size()));
                if (agresseur != cible && agresseur.getSexe() == cible.getSexe()) {
                    meute.tenterDomination(agresseur, cible);
                }
            }
            meute.decroitreRangs();
            meute.declarerOmegas();
        }
    }

    /**
     * Fait vieillir certains lycanthropes
     */
    private void faireVieillir() {
        for (Lycanthrope lycanthrope : this.getLycanthropes()) {
            if (this.aleatoire.nextInt(100) < CHANCE_VIEILLIR) {
                lycanthrope.vieillir();
            }
        }
    }

    /**
     * Génère un hurlement d'appartenance aléatoire, entendu par toute la colonie
     */
    private void genererHurlements() {
        ArrayList<Lycanthrope> tous = this.getLycanthropes();
        if (tous.isEmpty()) {
            return;
        }
        Lycanthrope hurleur = tous.get(this.aleatoire.nextInt(tous.size()));
        if (!hurleur.estSolitaire()) {
            this.diffuser(hurleur.hurler(TypeHurlement.APPARTENANCE));
        }
    }

    /**
     * Transforme quelques lycanthropes en humains (certains quittent la colonie)
     */
    private void transformerEnHumains() {
        for (Lycanthrope lycanthrope : this.getLycanthropes()) {
            if (this.aleatoire.nextInt(100) < CHANCE_HUMAIN) {
                lycanthrope.seTransformerEnHumain(this.aleatoire);
            }
        }
        Iterator<Lycanthrope> iter = this.solitaires.iterator();
        while (iter.hasNext()) {
            if (!iter.next().isVivant()) {
                iter.remove();
            }
        }
    }

    /**
     * De temps en temps, des ω se dispersent et deviennent solitaires
     */
    private void disperserOmegas() {
        for (Meute meute : this.meutes) {
            ArrayList<Lycanthrope> partants = new ArrayList<Lycanthrope>();
            for (Lycanthrope lycanthrope : meute.getMembres()) {
                if (lycanthrope.getRang() == Rang.OMEGA && this.aleatoire.nextInt(100) < CHANCE_DISPERSION) {
                    partants.add(lycanthrope);
                }
            }
            for (Lycanthrope lycanthrope : partants) {
                lycanthrope.quitterMeute();
                this.solitaires.add(lycanthrope);
                System.out.println(lycanthrope.getNom() + " quitte sa meute et devient solitaire.");
            }
        }
    }

    /**
     * @return tous les lycanthropes (des meutes et solitaires)
     */
    public ArrayList<Lycanthrope> getLycanthropes() {
        ArrayList<Lycanthrope> tous = new ArrayList<Lycanthrope>();
        for (Meute meute : this.meutes) {
            tous.addAll(meute.getMembres());
        }
        tous.addAll(this.solitaires);
        return tous;
    }

    public ArrayList<Meute> getMeutes() { return this.meutes; }
    public LinkedList<Lycanthrope> getSolitaires() { return this.solitaires; }
    public int getTour() { return this.tour; }
}
