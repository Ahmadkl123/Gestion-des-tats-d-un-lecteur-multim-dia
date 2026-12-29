public class Arrete implements EtatLecteur {
    @Override
    public void lire(Lecteur lecteur) {
        System.out.println("Démarrage de la lecture...");
        lecteur.changerEtat(new EnLecture());
    }

    @Override
    public void mettreEnPause(Lecteur lecteur) {
        System.out.println("Action refusée : impossible de mettre en pause, le lecteur est arrêté.");
    }

    @Override
    public void arreter(Lecteur lecteur) {
        System.out.println("Le lecteur est déjà arrêté.");
    }

    @Override
    public String toString() {
        return "Arrêté";
    }
}