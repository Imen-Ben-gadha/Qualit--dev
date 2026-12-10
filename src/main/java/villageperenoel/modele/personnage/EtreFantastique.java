package villageperenoel.modele.personnage;

/**
 * Être fantastique (lutin, fée de Noël, lycanthrope, bonhomme de neige, esprit du Nord)
 * Interface car elle concerne à la fois des humanoïdes et des créatures
 */
public interface EtreFantastique {

    /**
     * Se comporte en être fantastique, ce qui augmente la magie de Noël
     */
    void seComporterEnEtreFantastique();
}
