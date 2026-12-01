
package tp.threads.gare;

public class TestGare {

    public static void main(String[] args) {

        // 1. Creer une gare partagee
        Gare gare = new Gare();

        System.out.println("=== OUVERTURE DE LA GARE ===");

        // 2. Creer 5 passagers
        for (int i = 1; i <= 5; i++) {

            Passager p = new Passager(
                "Passager-" + i,
                gare
            );

            Thread t = new Thread(p);

            t.start();
        }

        // 3. Creer un train
        // Capacite : 3 places
        // Arrivee : 3000 ms
        // Stationnement : 2000 ms
        Train train = new Train(gare, 3, 3000, 2000);

        // 4. Demarrer le train
        train.start();

        // 5. Attendre la fin du train
        try {

            train.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("============================");

        System.out.println("Le programme est termine.");
    }
}
