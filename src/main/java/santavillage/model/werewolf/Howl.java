package santavillage.model.werewolf;

import santavillage.model.enums.HowlType;
import santavillage.model.character.Werewolf;

/**
 * Hurlement émis par un lycanthrope (perçu depuis n'importe où)
 */
public class Howl {
    private final Werewolf emitter;
    private final HowlType type;

    /**
     * Constructeur
     *
     * @param emitter lycanthrope qui hurle
     * @param type    type de hurlement
     */
    public Howl(Werewolf emitter, HowlType type) {
        this.emitter = emitter;
        this.type = type;
    }

    /**
     * Affiche les caractéristiques du hurlement
     */
    public void display() {
        System.out.println(this);
    }

    public Werewolf getEmitter() { return this.emitter; }
    public HowlType getType() { return this.type; }

    @Override
    public String toString() {
        return "Hurlement " + this.type + " de " + this.emitter.getName();
    }
}
