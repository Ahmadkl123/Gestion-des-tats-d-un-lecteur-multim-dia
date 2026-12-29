public class EnPause implements EtatLecteur {
    @Override
    public void lire(Lecteur lecteur) {
        System.out.println("Reprise de la lecture...");
        lecteur.changerEtat(new EnLecture());
    }

    @Override
    public void mettreEnPause(Lecteur lecteur) {
        System.out.println("Le lecteur est déjà en pause.");
    }

    @Override
    public void arreter(Lecteur lecteur) {
        System.out.println("Arrêt du lecteur depuis la pause...");
        lecteur.changerEtat(new Arrete());
    }

    @Override
    public String toString() {
        return "En pause";
    }
}