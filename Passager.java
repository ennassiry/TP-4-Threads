
package tp.threads.gare;

public class Passager implements Runnable {

    private final String nom;
    private final Gare gare;

    // Constructeur
    public Passager(String nom, Gare gare) {

        this.nom = nom;

        this.gare = gare;
    }

    // Travail du passager
    @Override
    public void run() {

        try {

            // Attendre un train et essayer d'embarquer
            gare.attendreTrain(nom);

        } catch (InterruptedException e) {

            System.out.println(nom + " a ete interrompu.");

            Thread.currentThread().interrupt();
        }
    }
}
