package villageperenoel.controleur;

import java.util.Random;

import villageperenoel.modele.batiment.Batiment;
import villageperenoel.modele.batiment.Reserve;
import villageperenoel.modele.enums.Farce;
import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.personnage.BonhommeDeNeige;
import villageperenoel.modele.personnage.Creature;
import villageperenoel.modele.personnage.Humanoide;
import villageperenoel.modele.personnage.Lutin;
import villageperenoel.modele.personnage.Personnage;
import villageperenoel.modele.village.Village;

/**
 * Aspect temporel de la gestion du village du Père Noël
 * À chaque tour, des événements aléatoires arrivent puis la main est passée
 * au Père Noël (donc à l'utilisateur), avec un nombre d'actions limité
 */
public class Simulation {
    /** 3 actions : assez pour réagir, pas assez pour tout régler */
    public static final int ACTIONS_PAR_TOUR = 3;
    /** 24 tours, comme 24 heures avant la nuit de Noël : la partie finit forcément */
    public static final int TOURS_MAX = 24;
    /** Victoire à 80 % et défaite à 20 % de la magie maximale, autour du départ à 50 % */
    private static final int POURCENTAGE_VICTOIRE = 80;
    private static final int POURCENTAGE_DEFAITE = 20;

    /** Chances en % des événements de chaque tour : la faim est la plus fréquente */
    private static final int CHANCE_FAIM = 50;
    private static final int CHANCE_FATIGUE = 40;
    private static final int CHANCE_SALISSURE = 25;
    private static final int CHANCE_APPROVISIONNEMENT = 50;
    private static final int CHANCE_SON = 20;
    private static final int CHANCE_FARCEUR = 15;
    private static final int CHANCE_SAGE = 40;

    /** À 80 de faim ou de fatigue on perd 3 de magie ; une rencontre funèbre en fait perdre 25 (« drastiquement ») */
    private static final int SEUIL_EPUISEMENT = 80;
    private static final int PERTE_EPUISEMENT = 3;
    private static final int PERTE_RENCONTRE_FUNEBRE = 25;

    private final Village village;
    private final Menu menu;
    private final Random aleatoire;
    private int tour;
    private final int seuilVictoire;
    private final int seuilDefaite;

    /**
     * Constructeur : les seuils dépendent du nombre de personnages au départ
     *
     * @param village village simulé
     * @param menu    menu du joueur
     * @param aleatoire  générateur de nombres aléatoires
     */
    public Simulation(Village village, Menu menu, Random aleatoire) {
        this.village = village;
        this.menu = menu;
        this.aleatoire = aleatoire;
        this.tour = 0;
        int magieMax = village.getNombrePersonnages() * Personnage.MAX;
        this.seuilVictoire = magieMax * POURCENTAGE_VICTOIRE / 100;
        this.seuilDefaite = magieMax * POURCENTAGE_DEFAITE / 100;
    }

    /**
     * Lance la partie jusqu'à la victoire, la défaite ou l'abandon
     */
    public void lancer() {
        boolean enCours = true;
        while (enCours) {
            this.tour = this.tour + 1;
            System.out.println();
            System.out.println("========== Tour " + this.tour + "/" + TOURS_MAX + " ==========");
            this.jouerEvenements();
            System.out.println("Magie de Noël totale : " + this.village.getMagieTotale()
                    + " (victoire à " + this.seuilVictoire + ", défaite à " + this.seuilDefaite + ")");
            if (this.estGagne()) {
                System.out.println("VICTOIRE ! Le Père Noël part en tournée !");
                enCours = false;
            } else if (this.estPerdu()) {
                System.out.println("DÉFAITE... Pas assez de magie : Noël est annulé.");
                enCours = false;
            } else {
                enCours = this.menu.jouer(this.village, ACTIONS_PAR_TOUR);
            }
        }
    }

    /**
     * Tous les événements aléatoires d'un tour, puis les activités des bâtiments
     */
    public void jouerEvenements() {
        this.affamerEtFatiguer();
        this.salirBatiments();
        this.remplirReserves();
        this.faireDuBruit();
        this.gererLutinsFarceurs();
        for (Batiment batiment : this.village.getBatiments()) {
            batiment.faireActivites();
        }
        this.fondreBonshommesDeNeige();
        this.rencontresFunebres();
        for (Batiment batiment : this.village.getBatiments()) {
            batiment.retirerMorts();
        }
    }

    /**
     * @return vrai si la magie totale atteint le seuil de victoire
     */
    public boolean estGagne() {
        return this.village.getMagieTotale() >= this.seuilVictoire;
    }

    /**
     * @return vrai si la magie est trop faible ou si la nuit de Noël est arrivée
     */
    public boolean estPerdu() {
        return this.village.getMagieTotale() <= this.seuilDefaite || this.tour >= TOURS_MAX;
    }

    /**
     * Tire au sort un événement
     *
     * @param pourcentage probabilité en %
     * @return vrai si l'événement a lieu
     */
    private boolean arrive(int pourcentage) {
        return this.aleatoire.nextInt(100) < pourcentage;
    }

    /**
     * Modifie aléatoirement l'état de certains personnages (les affamer, les fatiguer)
     * Un personnage à bout perd de la magie
     */
    private void affamerEtFatiguer() {
        for (Personnage personnage : this.village.getPersonnages()) {
            if (this.arrive(CHANCE_FAIM)) {
                personnage.augmenterFaim(1 + this.aleatoire.nextInt(15));
            }
            if (!personnage.isEnRepos() && this.arrive(CHANCE_FATIGUE)) {
                personnage.augmenterFatigue(1 + this.aleatoire.nextInt(12));
            }
            if (personnage.getFaim() >= SEUIL_EPUISEMENT || personnage.getFatigue() >= SEUIL_EPUISEMENT) {
                personnage.diminuerMagie(PERTE_EPUISEMENT);
                System.out.println(personnage.getNom() + " est à bout et perd de la magie.");
            }
        }
    }

    /**
     * Modifie aléatoirement l'état de propreté de certains bâtiments
     */
    private void salirBatiments() {
        for (Batiment batiment : this.village.getBatiments()) {
            if (this.arrive(CHANCE_SALISSURE)) {
                batiment.salir();
            }
        }
    }

    /**
     * Augmente aléatoirement les quantités de certaines nourritures dans les réserves
     */
    private void remplirReserves() {
        Nourriture[] nourritures = Nourriture.values();
        for (Batiment batiment : this.village.getBatiments()) {
            if (batiment instanceof Reserve && this.arrive(CHANCE_APPROVISIONNEMENT)) {
                Reserve reserve = (Reserve) batiment;
                Nourriture nourriture = nourritures[this.aleatoire.nextInt(nourritures.length)];
                int ajoute = reserve.ajouter(nourriture, 1 + this.aleatoire.nextInt(6));
                if (ajoute > 0) {
                    System.out.println(reserve.getNom() + " reçoit " + ajoute + " " + nourriture);
                }
            }
        }
    }

    /**
     * Génère aléatoirement l'émission de sons de certains personnages
     */
    private void faireDuBruit() {
        for (Personnage personnage : this.village.getPersonnages()) {
            personnage.calmer();
            if (this.arrive(CHANCE_SON)) {
                personnage.emettreSon();
            }
        }
    }

    /**
     * Des lutins deviennent farceurs, font des farces puis redeviennent sages
     */
    private void gererLutinsFarceurs() {
        Farce[] farces = Farce.values();
        for (Batiment batiment : this.village.getBatiments()) {
            for (Personnage personnage : batiment.getPersonnages()) {
                if (personnage instanceof Lutin) {
                    Lutin lutin = (Lutin) personnage;
                    if (lutin.isFarceur()) {
                        lutin.faireFarce(farces[this.aleatoire.nextInt(farces.length)], batiment.getPersonnages());
                        if (this.arrive(CHANCE_SAGE)) {
                            lutin.redevenirSage();
                        }
                    } else if (this.arrive(CHANCE_FARCEUR)) {
                        lutin.devenirFarceur();
                        System.out.println(lutin.getNom() + " devient un lutin farceur !");
                    }
                }
            }
        }
    }

    /**
     * Les bonshommes de neige restés trop longtemps en intérieur fondent
     */
    private void fondreBonshommesDeNeige() {
        for (Batiment batiment : this.village.getBatiments()) {
            for (Personnage personnage : batiment.getPersonnages()) {
                if (personnage instanceof BonhommeDeNeige) {
                    BonhommeDeNeige bonhomme = (BonhommeDeNeige) personnage;
                    if (bonhomme.passerUnTour(batiment.estInterieur())) {
                        System.out.println(bonhomme.getNom() + " a fondu...");
                    }
                }
            }
        }
    }

    /**
     * Génère aléatoirement des rencontres funèbres : dans un même bâtiment,
     * une créature peut dévorer un humanoïde, surtout s'il se repose ou s'il est bruyant
     * Les autres humanoïdes présents perdent beaucoup de magie
     */
    private void rencontresFunebres() {
        for (Batiment batiment : this.village.getBatiments()) {
            for (Personnage predateur : batiment.getPersonnages()) {
                if (predateur instanceof Creature && predateur.isVivant()) {
                    Creature creature = (Creature) predateur;
                    for (Personnage proie : batiment.getPersonnages()) {
                        if (proie instanceof Humanoide && proie.isVivant()
                                && this.arrive(chanceDevorer(creature, proie))) {
                            proie.mourir();
                            System.out.println("RENCONTRE FUNÈBRE : " + creature.getNom()
                                    + " dévore " + proie.getNom() + " !");
                            this.choquerTemoins(batiment);
                        }
                    }
                }
            }
        }
    }

    /**
     * Les humanoïdes qui assistent à une rencontre funèbre perdent beaucoup de magie
     */
    private void choquerTemoins(Batiment batiment) {
        for (Personnage temoin : batiment.getPersonnages()) {
            if (temoin instanceof Humanoide && temoin.isVivant()) {
                temoin.diminuerMagie(PERTE_RENCONTRE_FUNEBRE);
            }
        }
    }

    /**
     * Chance (en %) qu'une créature dévore un humanoïde :
     * triplée s'il se repose, doublée s'il est bruyant
     *
     * @param creature créature
     * @param proie     humanoïde
     * @return la chance en pourcentage
     */
    public static int chanceDevorer(Creature creature, Personnage proie) {
        int chance = creature.getDangerosite();
        if (proie.isEnRepos()) {
            chance = chance * 3;
        } else if (proie.isBruyant()) {
            chance = chance * 2;
        }
        return chance;
    }

    public int getTour() { return this.tour; }
}
