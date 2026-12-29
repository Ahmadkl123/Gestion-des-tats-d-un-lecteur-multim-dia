public class Main {
    public static void main(String[] args) {
        Lecteur lecteur = new Lecteur();

        // 1. Afficher l'état initial
        lecteur.afficherEtat();

        // 2. Essayer de mettre en pause alors qu'il est arrêté
        lecteur.mettreEnPause();

        // 3. Démarrer la lecture, puis mettre en pause
        lecteur.lire();
        lecteur.afficherEtat();
        lecteur.mettreEnPause();
        lecteur.afficherEtat();

        // 4. Reprendre la lecture depuis l'état EnPause
        lecteur.lire();
        lecteur.afficherEtat();

        // 5. Arrêter le lecteur pendant la lecture
        lecteur.arreter();
        lecteur.afficherEtat();
    }
}