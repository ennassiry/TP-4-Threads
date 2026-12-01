
package tp.threads.basic;

public class TwoThread extends Thread {

    // Constructeur avec le nom du thread
    public TwoThread(String name) {
        super(name);
    }

    // Méthode exécutée par chaque thread
    @Override
    public void run() {

        try {
            // 1. Délai initial aléatoire entre 0 et 1000 ms
            long startDelay = (long) (Math.random() * 1000);

            System.out.println(
                getName() + " attend " + startDelay + " ms avant de commencer."
            );

            Thread.sleep(startDelay);

            // 2. Compter de 1 à 10
            for (int i = 1; i <= 10; i++) {

                // Afficher le nom du thread et le compteur
                System.out.println(getName() + " : " + i);

                // 3. Pause aléatoire entre 0 et 5000 ms
                long pause = (long) (Math.random() * 5000);

                Thread.sleep(pause);
            }

            // 4. Message de fin
            System.out.println(
                "*** " + getName() + " a fini de compter jusqu'à 10"
            );

        } catch (InterruptedException e) {

            System.out.println(getName() + " a été interrompu.");

            // Restaurer le statut d'interruption
            Thread.currentThread().interrupt();
        }
    }

    // Méthode principale
    public static void main(String[] args) {

        // 1. Nombre de threads par défaut
        int n = 3;

        // 2. Lire le nombre de threads depuis les arguments
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);

            } catch (NumberFormatException e) {
                System.out.println(
                    "Paramètre invalide, utilisation de n=3 par défaut."
                );
            }
        }

        // 3. Limiter le nombre de threads entre 1 et 10
        if (n < 1) {
            n = 1;
        }

        if (n > 10) {
            n = 10;
        }

        // 4. Nommer le thread principal
        Thread.currentThread().setName("Main");

        System.out.println("Thread principal : " +
                           Thread.currentThread().getName());

        System.out.println("Nombre de threads : " + n);

        // 5. Créer un tableau de threads
        TwoThread[] threads = new TwoThread[n];

        // 6. Créer et démarrer les threads
        for (int i = 0; i < n; i++) {

            threads[i] = new TwoThread("Worker-" + (i + 1));

            threads[i].start();
        }

        // 7. Attendre la terminaison de tous les threads
        for (int i = 0; i < n; i++) {

            try {
                threads[i].join();

            } catch (InterruptedException e) {

                System.out.println("Le thread principal a été interrompu.");

                Thread.currentThread().interrupt();
                return;
            }
        }

        // 8. Message final
        System.out.println("--------------------------------");

        System.out.println("Tous les threads ont terminé.");

        System.out.println("Fin du programme.");
    }
}
