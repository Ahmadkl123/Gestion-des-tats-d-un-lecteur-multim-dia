public interface EtatLecteur {
    void lire(Lecteur lecteur);
    void mettreEnPause(Lecteur lecteur);
    void arreter(Lecteur lecteur);
}