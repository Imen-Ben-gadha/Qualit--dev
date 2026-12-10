package villageperenoel.modele.village;

/**
 * Horloge du village : une tâche (Runnable) exécutée dans un thread à part
 * Toutes les secondes, l'horloge avance de 10 minutes
 * Les méthodes sont synchronized car deux threads l'utilisent :
 * le thread de l'horloge et le thread principal (le jeu)
 *
 * Utilisation :
 *   Horloge horloge = new Horloge();
 *   Thread thread = new Thread(horloge);
 *   thread.start();
 */
public class Horloge implements Runnable {
    /** 1 seconde réelle par tic */
    private static final int DUREE_TIC = 1000;
    /** 10 minutes par tic : on voit l'heure avancer pendant la partie */
    private static final int MINUTES_PAR_TIC = 10;

    private int heure;
    private int minute;
    private boolean enMarche;

    /**
     * Constructeur : l'horloge commence à 8h00
     */
    public Horloge() {
        this.heure = 8;
        this.minute = 0;
        this.enMarche = true;
    }

    /**
     * Code exécuté par le thread : avance toutes les secondes
     */
    @Override
    public void run() {
        while (this.isEnMarche()) {
            try {
                Thread.sleep(DUREE_TIC);
            } catch (InterruptedException e) {
                this.arreter();
            }
            this.avancer();
        }
    }

    /**
     * Avance l'horloge de 10 minutes
     */
    public synchronized void avancer() {
        this.minute = this.minute + MINUTES_PAR_TIC;
        if (this.minute >= 60) {
            this.minute = 0;
            this.heure = (this.heure + 1) % 24;
        }
    }

    /**
     * Arrête l'horloge (le thread se termine)
     */
    public synchronized void arreter() {
        this.enMarche = false;
    }

    /**
     * @return vrai si l'horloge tourne
     */
    public synchronized boolean isEnMarche() {
        return this.enMarche;
    }

    /**
     * @return l'heure sous la forme 8h05
     */
    public synchronized String getHeure() {
        if (this.minute < 10) {
            return this.heure + "h0" + this.minute;
        }
        return this.heure + "h" + this.minute;
    }
}
