package santavillage.model.village;

/**
 * Horloge du village : une tâche (Runnable) exécutée dans un thread à part
 * Toutes les secondes, l'horloge avance de 10 minutes
 * Les méthodes sont synchronized car deux threads l'utilisent :
 * le thread de l'horloge et le thread principal (le jeu)
 *
 * Utilisation :
 *   Clock clock = new Clock();
 *   Thread thread = new Thread(clock);
 *   thread.start();
 */
public class Clock implements Runnable {
    /** 1 seconde réelle par tic */
    private static final int TICK_DURATION = 1000;
    /** 10 minutes par tic : on voit l'heure avancer pendant la partie */
    private static final int MINUTES_PER_TICK = 10;

    private int time;
    private int minute;
    private boolean running;

    /**
     * Constructeur : l'horloge commence à 8h00
     */
    public Clock() {
        this.time = 8;
        this.minute = 0;
        this.running = true;
    }

    /**
     * Code exécuté par le thread : avance toutes les secondes
     */
    @Override
    public void run() {
        while (this.isRunning()) {
            try {
                Thread.sleep(TICK_DURATION);
            } catch (InterruptedException e) {
                this.stop();
            }
            this.advance();
        }
    }

    /**
     * Avance l'horloge de 10 minutes
     */
    public synchronized void advance() {
        this.minute = this.minute + MINUTES_PER_TICK;
        if (this.minute >= 60) {
            this.minute = 0;
            this.time = (this.time + 1) % 24;
        }
    }

    /**
     * Arrête l'horloge (le thread se termine)
     */
    public synchronized void stop() {
        this.running = false;
    }

    /**
     * @return vrai si l'horloge tourne
     */
    public synchronized boolean isRunning() {
        return this.running;
    }

    /**
     * @return l'heure sous la forme 8h05
     */
    public synchronized String getTime() {
        if (this.minute < 10) {
            return this.time + "h0" + this.minute;
        }
        return this.time + "h" + this.minute;
    }
}
