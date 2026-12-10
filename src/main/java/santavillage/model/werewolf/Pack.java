package santavillage.model.werewolf;

import java.util.ArrayList;
import java.util.Random;

import santavillage.model.enums.AgeCategory;
import santavillage.model.enums.Rank;
import santavillage.model.enums.Sex;
import santavillage.model.enums.HowlType;
import santavillage.model.character.Werewolf;
import santavillage.util.Sorting;

/**
 * Meute de lycanthropes, organisée selon une hiérarchie stricte dirigée par le couple α
 */
public class Pack {
    /** -3 : il faut plusieurs échecs pour perdre un rang */
    public static final int RANK_LOSS_THRESHOLD = -3;
    /** Un adulte sous 60 % de la force moyenne devient ω */
    private static final double OMEGA_STRENGTH_RATIO = 0.6;

    private final String name;
    private final ArrayList<Werewolf> members;
    private AlphaCouple couple;

    /**
     * Constructeur : la meute est vide
     *
     * @param name nom de la meute
     */
    public Pack(String name) {
        this.name = name;
        this.members = new ArrayList<Werewolf>();
        this.couple = null;
    }

    /**
     * Ajoute un lycanthrope à la meute
     *
     * @param werewolf lycanthrope ajouté
     */
    public void add(Werewolf werewolf) {
        if (this.members.contains(werewolf)) {
            return;
        }
        this.members.add(werewolf);
        werewolf.setPack(this);
    }

    /**
     * Enlève un lycanthrope de la meute : il devient solitaire (sans rang)
     *
     * @param werewolf lycanthrope enlevé
     */
    public void remove(Werewolf werewolf) {
        this.members.remove(werewolf);
        werewolf.setPack(null);
        werewolf.setRank(null);
        if (this.couple != null && this.couple.contains(werewolf)) {
            this.couple = null;
        }
    }

    /**
     * Crée une nouvelle hiérarchie avec tous les membres :
     * couple α (mâle et femelle adultes les plus forts), puis rangs β, γ...
     * par niveau décroissant pour chaque sexe, puis déclaration des ω
     */
    public void createHierarchy() {
        Werewolf male = this.strongestAdult(Sex.MALE);
        Werewolf female = this.strongestAdult(Sex.FEMALE);
        this.couple = null;
        if (male != null && female != null) {
            this.couple = new AlphaCouple(male, female);
            male.setRank(Rank.ALPHA);
            female.setRank(Rank.ALPHA);
        }

        ArrayList<Werewolf> sorted = new ArrayList<Werewolf>(this.members);
        Sorting.insertionSort(sorted, new LevelComparator());

        Rank maleRank = Rank.BETA;
        Rank femaleRank = Rank.BETA;
        for (int i = sorted.size() - 1; i >= 0; i--) {
            Werewolf werewolf = sorted.get(i);
            if (!this.isInCouple(werewolf)) {
                if (werewolf.getSex() == Sex.MALE) {
                    werewolf.setRank(maleRank);
                    maleRank = maleRank.lower();
                } else {
                    werewolf.setRank(femaleRank);
                    femaleRank = femaleRank.lower();
                }
            }
        }
        this.declareOmegas();
    }

    /**
     * Constitue un couple α en fonction d'un mâle α : il est associé à la femelle
     * adulte de plus haut niveau (cela peut être l'ancienne femelle α)
     * Une femelle déchue du couple α prend le même rang que son ancien conjoint
     *
     * @param male nouveau mâle α
     */
    public void formAlphaCouple(Werewolf male) {
        Werewolf female = this.bestAdultFemale();
        if (female == null) {
            return;
        }
        if (this.couple != null && this.couple.getFemale() != female) {
            this.couple.getFemale().setRank(this.couple.getMale().getRank());
        }
        male.setRank(Rank.ALPHA);
        female.setRank(Rank.ALPHA);
        this.couple = new AlphaCouple(male, female);
        System.out.println("Nouveau " + this.couple + " dans " + this.name);
    }

    /**
     * Reforme le couple α s'il a disparu (un alpha a quitté la meute
     * ou s'est transformé en humain) : le mâle adulte le plus fort devient
     * le nouveau mâle α. Les anciens α restés sans couple redescendent au rang beta.
     *
     * @return vrai si un nouveau couple α a été constitué
     */
    public boolean reformAlphaCouple() {
        if (this.couple != null) {
            return false;
        }
        Werewolf male = this.strongestAdult(Sex.MALE);
        if (male == null || this.bestAdultFemale() == null) {
            return false;
        }
        for (Werewolf werewolf : this.members) {
            if (werewolf.getRank() == Rank.ALPHA) {
                werewolf.setRank(Rank.BETA);
            }
        }
        this.formAlphaCouple(male);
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
     * @param aggressor lycanthrope qui tente la domination
     * @param target    lycanthrope visé
     * @return vrai si la domination a réussi
     */
    public boolean attemptDomination(Werewolf aggressor, Werewolf target) {
        if (this.couple != null && this.couple.getFemale() == target) {
            return false;
        }
        double perceivedStrength = aggressor.getStrength() * (1 + aggressor.getImpetuosity());
        if (perceivedStrength < target.getStrength()) {
            return false;
        }
        System.out.println(aggressor.getName() + " tente de dominer " + target.getName());
        aggressor.howl(HowlType.DOMINATION);

        if (aggressor.getLevel() > target.getLevel() || target.getRank() == Rank.OMEGA) {
            target.howl(HowlType.SUBMISSION);
            aggressor.increaseDomination();
            target.decreaseDomination();
            if (target.getRank() != null && target.getRank().isHigherThan(aggressor.getRank())) {
                boolean targetWasAlphaMale = this.couple != null && this.couple.getMale() == target;
                Rank aggressorRank = aggressor.getRank();
                aggressor.setRank(target.getRank());
                target.setRank(aggressorRank);
                if (targetWasAlphaMale) {
                    this.formAlphaCouple(aggressor);
                }
            }
            return true;
        }
        target.howl(HowlType.AGGRESSION);
        aggressor.decreaseDomination();
        return false;
    }

    /**
     * Décroît naturellement les rangs : un lycanthrope dont le facteur de domination
     * est trop bas perd un rang, sauf s'il est le dernier de son sexe à l'avoir
     */
    public void decreaseRanks() {
        for (Werewolf werewolf : this.members) {
            Rank rank = werewolf.getRank();
            if (!this.isInCouple(werewolf) && rank != null && rank != Rank.OMEGA
                    && werewolf.getDominationFactor() < RANK_LOSS_THRESHOLD
                    && this.countSameRankAndSex(werewolf) > 1) {
                werewolf.setRank(rank.lower());
                werewolf.resetDomination();
                System.out.println(werewolf.getName() + " perd un rang : " + werewolf.getRank());
            }
        }
    }

    /**
     * Déclare ω les adultes dont la force est insuffisante
     * par rapport à la moyenne du groupe
     */
    public void declareOmegas() {
        if (this.members.isEmpty()) {
            return;
        }
        int total = 0;
        for (Werewolf werewolf : this.members) {
            total = total + werewolf.getStrength();
        }
        double average = (double) total / this.members.size();
        for (Werewolf werewolf : this.members) {
            if (!this.isInCouple(werewolf) && werewolf.getAgeCategory() == AgeCategory.ADULT
                    && werewolf.getStrength() < average * OMEGA_STRENGTH_RATIO) {
                werewolf.setRank(Rank.OMEGA);
            }
        }
    }

    /**
     * Lance une reproduction : les jeunes rejoignent la meute
     * avec le rang γ (ou β s'il n'y en a pas déjà dans la meute)
     *
     * @param random générateur aléatoire
     */
    public void startReproduction(Random random) {
        if (this.couple == null) {
            return;
        }
        Rank youngRank = Rank.GAMMA;
        if (!this.rankExists(Rank.BETA)) {
            youngRank = Rank.BETA;
        }
        for (Werewolf young : this.couple.reproduce(random)) {
            this.add(young);
            young.setRank(youngRank);
        }
    }

    /**
     * Affiche les caractéristiques de la meute et de ses lycanthropes
     */
    public void display() {
        System.out.println("=== " + this.name + " (" + this.members.size() + " lycanthropes) ===");
        if (this.couple != null) {
            this.couple.display();
        }
        for (Werewolf werewolf : this.members) {
            System.out.println("  " + werewolf);
        }
    }

    /**
     * @return vrai si le lycanthrope fait partie du couple α
     */
    private boolean isInCouple(Werewolf werewolf) {
        return this.couple != null && this.couple.contains(werewolf);
    }

    /**
     * @return l'adulte le plus fort du sexe demandé (ou null)
     */
    private Werewolf strongestAdult(Sex sex) {
        Werewolf best = null;
        for (Werewolf werewolf : this.members) {
            if (werewolf.getSex() == sex && werewolf.getAgeCategory() == AgeCategory.ADULT
                    && (best == null || werewolf.getStrength() > best.getStrength())) {
                best = werewolf;
            }
        }
        return best;
    }

    /**
     * @return la femelle adulte de plus haut niveau (ou null)
     */
    private Werewolf bestAdultFemale() {
        Werewolf best = null;
        for (Werewolf werewolf : this.members) {
            if (werewolf.getSex() == Sex.FEMALE && werewolf.getAgeCategory() == AgeCategory.ADULT
                    && (best == null || werewolf.getLevel() > best.getLevel())) {
                best = werewolf;
            }
        }
        return best;
    }

    /**
     * @return le nombre de membres du même sexe ayant le même rang
     */
    private int countSameRankAndSex(Werewolf reference) {
        int number = 0;
        for (Werewolf werewolf : this.members) {
            if (werewolf.getRank() == reference.getRank() && werewolf.getSex() == reference.getSex()) {
                number = number + 1;
            }
        }
        return number;
    }

    /**
     * @return vrai si au moins un membre a ce rang
     */
    private boolean rankExists(Rank rank) {
        for (Werewolf werewolf : this.members) {
            if (werewolf.getRank() == rank) {
                return true;
            }
        }
        return false;
    }

    public String getName() { return this.name; }
    public ArrayList<Werewolf> getMembers() { return this.members; }
    public AlphaCouple getCouple() { return this.couple; }
}
