public class Lecteur {
    private EtatLecteur etat;

    public Lecteur() {
        // Tout nouveau lecteur est initialisé à l'état Arrêté
        this.etat = new Arrete();
    }

    public void changerEtat(EtatLecteur e) {
        this.etat = e;
    }

    public void lire() {
        etat.lire(this);
    }

    public void mettreEnPause() {
        etat.mettreEnPause(this);
    }

    public void arreter() {
        etat.arreter(this);
    }

    public void afficherEtat() {
        System.out.println("État actuel du lecteur : " + etat);
    }
}