package santavillage.model.character;

/**
 * Être fantastique (lutin, fée de Noël, lycanthrope, bonhomme de neige, esprit du Nord)
 * Interface car elle concerne à la fois des humanoïdes et des créatures
 */
public interface FantasticBeing {

    /**
     * Se comporte en être fantastique, ce qui augmente la magie de Noël
     */
    void behaveAsFantasticBeing();
}
