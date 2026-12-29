public class EnLecture implements EtatLecteur {
    @Override
    public void lire(Lecteur lecteur) {
        System.out.println("Le lecteur est déjà en cours de lecture.");
    }

    @Override
    public void mettreEnPause(Lecteur lecteur) {
        System.out.println("Mise en pause de la lecture...");
        lecteur.changerEtat(new EnPause());
    }

    @Override
    public void arreter(Lecteur lecteur) {
        System.out.println("Arrêt de la lecture...");
        lecteur.changerEtat(new Arrete());
    }

    @Override
    public String toString() {
        return "En lecture";
    }
}