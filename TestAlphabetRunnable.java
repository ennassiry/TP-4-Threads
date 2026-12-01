
package tp.threads.runnable;

public class TestAlphabetRunnable {

    public static void main(String[] args) {

        // Création des tâches
        AlphabetRunnable A1 = new AlphabetRunnable();
        AlphabetRunnable A2 = new AlphabetRunnable();
        AlphabetRunnable A3 = new AlphabetRunnable();

        // Création des threads
        Thread T1 = new Thread(A1, "Alpha1");
        Thread T2 = new Thread(A2, "Alpha2");
        Thread T3 = new Thread(A3, "Alpha3");

        // Démarrage des threads
        T1.start();
        T2.start();
        T3.start();
    }
}
