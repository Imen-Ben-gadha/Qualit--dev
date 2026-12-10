package villageperenoel.modele.lycanthrope;

import java.util.ArrayList;
import java.util.Random;

import villageperenoel.modele.enums.CategorieAge;
import villageperenoel.modele.enums.Rang;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.TypeHurlement;
import villageperenoel.modele.personnage.Lycanthrope;
import villageperenoel.outils.Tri;

/**
 * Meute de lycanthropes, organisée selon une hiérarchie stricte dirigée par le couple α
 */
public class Meute {
    /** -3 : il faut plusieurs échecs pour perdre un rang */
    public static final int SEUIL_PERTE_RANG = -3;
    /** Un adulte sous 60 % de la force moyenne devient ω */
    private static final double RATIO_FORCE_OMEGA = 0.6;

    private final String nom;
    private final ArrayList<Lycanthrope> membres;
    private CoupleAlpha couple;

    /**
     * Constructeur : la meute est vide
     *
     * @param nom nom de la meute
     */
    public Meute(String nom) {
        this.nom = nom;
        this.membres = new ArrayList<Lycanthrope>();
        this.couple = null;
    }

    /**
     * Ajoute un lycanthrope à la meute
     *
     * @param lycanthrope lycanthrope ajouté
     */
    public void ajouter(Lycanthrope lycanthrope) {
        if (this.membres.contains(lycanthrope)) {
            return;
        }
        this.membres.add(lycanthrope);
        lycanthrope.setMeute(this);
    }

    /**
     * Enlève un lycanthrope de la meute : il devient solitaire (sans rang)
     *
     * @param lycanthrope lycanthrope enlevé
     */
    public void retirer(Lycanthrope lycanthrope) {
        this.membres.remove(lycanthrope);
        lycanthrope.setMeute(null);
        lycanthrope.setRang(null);
        if (this.couple != null && this.couple.contient(lycanthrope)) {
            this.couple = null;
        }
    }

    /**
     * Crée une nouvelle hiérarchie avec tous les membres :
     * couple α (mâle et femelle adultes les plus forts), puis rangs β, γ...
     * par niveau décroissant pour chaque sexe, puis déclaration des ω
     */
    public void creerHierarchie() {
        Lycanthrope male = this.plusFortAdulte(Sexe.MALE);
        Lycanthrope femelle = this.plusFortAdulte(Sexe.FEMELLE);
        this.couple = null;
        if (male != null && femelle != null) {
            this.couple = new CoupleAlpha(male, femelle);
            male.setRang(Rang.ALPHA);
            femelle.setRang(Rang.ALPHA);
        }

        ArrayList<Lycanthrope> tries = new ArrayList<Lycanthrope>(this.membres);
        Tri.triParInsertion(tries, new ComparateurNiveau());

        Rang rangMales = Rang.BETA;
        Rang rangFemelles = Rang.BETA;
        for (int i = tries.size() - 1; i >= 0; i--) {
            Lycanthrope lycanthrope = tries.get(i);
            if (!this.estDansLeCouple(lycanthrope)) {
                if (lycanthrope.getSexe() == Sexe.MALE) {
                    lycanthrope.setRang(rangMales);
                    rangMales = rangMales.inferieur();
                } else {
                    lycanthrope.setRang(rangFemelles);
                    rangFemelles = rangFemelles.inferieur();
                }
            }
        }
        this.declarerOmegas();
    }

    /**
     * Constitue un couple α en fonction d'un mâle α : il est associé à la femelle
     * adulte de plus haut niveau (cela peut être l'ancienne femelle α)
     * Une femelle déchue du couple α prend le même rang que son ancien conjoint
     *
     * @param male nouveau mâle α
     */
    public void constituerCoupleAlpha(Lycanthrope male) {
        Lycanthrope femelle = this.meilleureFemelleAdulte();
        if (femelle == null) {
            return;
        }
        if (this.couple != null && this.couple.getFemelle() != femelle) {
            this.couple.getFemelle().setRang(this.couple.getMale().getRang());
        }
        male.setRang(Rang.ALPHA);
        femelle.setRang(Rang.ALPHA);
        this.couple = new CoupleAlpha(male, femelle);
        System.out.println("Nouveau " + this.couple + " dans " + this.nom);
    }

    /**
     * Reforme le couple α s'il a disparu (un alpha a quitté la meute
     * ou s'est transformé en humain) : le mâle adulte le plus fort devient
     * le nouveau mâle α. Les anciens α restés sans couple redescendent au rang beta.
     *
     * @return vrai si un nouveau couple α a été constitué
     */
    public boolean reformerCoupleAlpha() {
        if (this.couple != null) {
            return false;
        }
        Lycanthrope male = this.plusFortAdulte(Sexe.MALE);
        if (male == null || this.meilleureFemelleAdulte() == null) {
            return false;
        }
        for (Lycanthrope lycanthrope : this.membres) {
            if (lycanthrope.getRang() == Rang.ALPHA) {
                lycanthrope.setRang(Rang.BETA);
            }
        }
        this.constituerCoupleAlpha(male);
        return this.couple != null;
    }
    /**
     * Un lycanthrope tente d'en dominer un autre
     * Il n'essaie que s'il considère la cible inférieure ou égale à sa force
     * (en fonction de son impétuosité) et si ce n'est pas la femelle α
     * Il réussit si son niveau est supérieur ou si la cible est ω :
     * si la cible avait un rang plus haut, ils échangent leurs rangs
     * Sinon, la cible se montre agressive
     *
     * @param agresseur lycanthrope qui tente la domination
     * @param cible    lycanthrope visé
     * @return vrai si la domination a réussi
     */
    public boolean tenterDomination(Lycanthrope agresseur, Lycanthrope cible) {
        if (this.couple != null && this.couple.getFemelle() == cible) {
            return false;
        }
        double forceRessentie = agresseur.getForce() * (1 + agresseur.getImpetuosite());
        if (forceRessentie < cible.getForce()) {
            return false;
        }
        System.out.println(agresseur.getNom() + " tente de dominer " + cible.getNom());
        agresseur.hurler(TypeHurlement.DOMINATION);

        if (agresseur.getNiveau() > cible.getNiveau() || cible.getRang() == Rang.OMEGA) {
            cible.hurler(TypeHurlement.SOUMISSION);
            agresseur.augmenterDomination();
            cible.diminuerDomination();
            if (cible.getRang() != null && cible.getRang().estPlusHautQue(agresseur.getRang())) {
                boolean cibleEtaitMaleAlpha = this.couple != null && this.couple.getMale() == cible;
                Rang rangAgresseur = agresseur.getRang();
                agresseur.setRang(cible.getRang());
                cible.setRang(rangAgresseur);
                if (cibleEtaitMaleAlpha) {
                    this.constituerCoupleAlpha(agresseur);
                }
            }
            return true;
        }
        cible.hurler(TypeHurlement.AGRESSIVITE);
        agresseur.diminuerDomination();
        return false;
    }

    /**
     * Décroît naturellement les rangs : un lycanthrope dont le facteur de domination
     * est trop bas perd un rang, sauf s'il est le dernier de son sexe à l'avoir
     */
    public void decroitreRangs() {
        for (Lycanthrope lycanthrope : this.membres) {
            Rang rang = lycanthrope.getRang();
            if (!this.estDansLeCouple(lycanthrope) && rang != null && rang != Rang.OMEGA
                    && lycanthrope.getFacteurDomination() < SEUIL_PERTE_RANG
                    && this.compterMemeRangEtSexe(lycanthrope) > 1) {
                lycanthrope.setRang(rang.inferieur());
                lycanthrope.reinitialiserDomination();
                System.out.println(lycanthrope.getNom() + " perd un rang : " + lycanthrope.getRang());
            }
        }
    }

    /**
     * Déclare ω les adultes dont la force est insuffisante
     * par rapport à la moyenne du groupe
     */
    public void declarerOmegas() {
        if (this.membres.isEmpty()) {
            return;
        }
        int total = 0;
        for (Lycanthrope lycanthrope : this.membres) {
            total = total + lycanthrope.getForce();
        }
        double moyenne = (double) total / this.membres.size();
        for (Lycanthrope lycanthrope : this.membres) {
            if (!this.estDansLeCouple(lycanthrope) && lycanthrope.getCategorieAge() == CategorieAge.ADULTE
                    && lycanthrope.getForce() < moyenne * RATIO_FORCE_OMEGA) {
                lycanthrope.setRang(Rang.OMEGA);
            }
        }
    }

    /**
     * Lance une reproduction : les jeunes rejoignent la meute
     * avec le rang γ (ou β s'il n'y en a pas déjà dans la meute)
     *
     * @param aleatoire générateur aléatoire
     */
    public void lancerReproduction(Random aleatoire) {
        if (this.couple == null) {
            return;
        }
        Rang rangJeunes = Rang.GAMMA;
        if (!this.existeRang(Rang.BETA)) {
            rangJeunes = Rang.BETA;
        }
        for (Lycanthrope jeune : this.couple.reproduire(aleatoire)) {
            this.ajouter(jeune);
            jeune.setRang(rangJeunes);
        }
    }

    /**
     * Affiche les caractéristiques de la meute et de ses lycanthropes
     */
    public void afficher() {
        System.out.println("=== " + this.nom + " (" + this.membres.size() + " lycanthropes) ===");
        if (this.couple != null) {
            this.couple.afficher();
        }
        for (Lycanthrope lycanthrope : this.membres) {
            System.out.println("  " + lycanthrope);
        }
    }

    /**
     * @return vrai si le lycanthrope fait partie du couple α
     */
    private boolean estDansLeCouple(Lycanthrope lycanthrope) {
        return this.couple != null && this.couple.contient(lycanthrope);
    }

    /**
     * @return l'adulte le plus fort du sexe demandé (ou null)
     */
    private Lycanthrope plusFortAdulte(Sexe sexe) {
        Lycanthrope meilleur = null;
        for (Lycanthrope lycanthrope : this.membres) {
            if (lycanthrope.getSexe() == sexe && lycanthrope.getCategorieAge() == CategorieAge.ADULTE
                    && (meilleur == null || lycanthrope.getForce() > meilleur.getForce())) {
                meilleur = lycanthrope;
            }
        }
        return meilleur;
    }

    /**
     * @return la femelle adulte de plus haut niveau (ou null)
     */
    private Lycanthrope meilleureFemelleAdulte() {
        Lycanthrope meilleur = null;
        for (Lycanthrope lycanthrope : this.membres) {
            if (lycanthrope.getSexe() == Sexe.FEMELLE && lycanthrope.getCategorieAge() == CategorieAge.ADULTE
                    && (meilleur == null || lycanthrope.getNiveau() > meilleur.getNiveau())) {
                meilleur = lycanthrope;
            }
        }
        return meilleur;
    }

    /**
     * @return le nombre de membres du même sexe ayant le même rang
     */
    private int compterMemeRangEtSexe(Lycanthrope reference) {
        int nombre = 0;
        for (Lycanthrope lycanthrope : this.membres) {
            if (lycanthrope.getRang() == reference.getRang() && lycanthrope.getSexe() == reference.getSexe()) {
                nombre = nombre + 1;
            }
        }
        return nombre;
    }

    /**
     * @return vrai si au moins un membre a ce rang
     */
    private boolean existeRang(Rang rang) {
        for (Lycanthrope lycanthrope : this.membres) {
            if (lycanthrope.getRang() == rang) {
                return true;
            }
        }
        return false;
    }

    public String getNom() { return this.nom; }
    public ArrayList<Lycanthrope> getMembres() { return this.membres; }
    public CoupleAlpha getCouple() { return this.couple; }
}
