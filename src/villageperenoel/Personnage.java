package villageperenoel;

public abstract class Personnage {
    private final String nom;
    private final String sexe;
    private final int age;
    private int faim;
    private boolean repos;
    private int magieDeNoel;

    protected Personnage(final String nom, final String sexe, final int age) {
        this.nom = nom;
        this.sexe = sexe;
        this.age = age;
        this.faim = 0;
        this.repos = false;
        this.magieDeNoel = 50;
    }

    public abstract String emettreSon();

    public void seReposer() {
        repos = true;
    }

    public void seMettreEnActivite() {
        repos = false;
    }

    public void seDeplacer() {
        System.out.println(nom + " se déplace.");
    }

    public void seRestaurer(final Nourriture nourriture) {
        if (!repos) {
            faim = faim - nourriture.getValeurNutritive();
            if (faim < 0) {
                faim = 0;
            }
        }
    }

    public void augmenterFaim(final int valeur) {
        faim += valeur;
        if (faim > 100) {
            faim = 100;
        }
    }

    public void augmenterMagie(final int valeur) {
        magieDeNoel += valeur;
        if (magieDeNoel > 100) {
            magieDeNoel = 100;
        }
    }

    public void diminuerMagie(final int valeur) {
        magieDeNoel -= valeur;
        if (magieDeNoel < 0) {
            magieDeNoel = 0;
        }
    }

    public String getNom() {
        return nom;
    }

    public String getSexe() {
        return sexe;
    }

    public int getAge() {
        return age;
    }

    public int getFaim() {
        return faim;
    }

    public boolean isRepos() {
        return repos;
    }

    public int getMagieDeNoel() {
        return magieDeNoel;
    }

    @Override
    public String toString() {
        return "Personnage{" +
                "nom='" + nom + '\'' +
                ", sexe=" + sexe +
                ", age=" + age +
                ", faim=" + faim +
                ", repos=" + repos +
                ", magieDeNoel=" + magieDeNoel +
                '}';
    }
}