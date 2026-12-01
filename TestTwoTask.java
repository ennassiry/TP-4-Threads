
package tp.threads.runnable;

public class TestTwoTask {

    public static void main(String[] args) {

        // Création des tâches
        Runnable task1 = new TwoTask("*****");
        Runnable task2 = new TwoTask("-----");

        // Création des threads
        Thread t1 = new Thread(task1, "Thread-1");
        Thread t2 = new Thread(task2, "Thread-2");

        // Démarrage des threads
        t1.start();
        t2.start();

        // Attendre la fin des deux threads
        try {
            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Tous les threads ont terminé.");
    }
}
