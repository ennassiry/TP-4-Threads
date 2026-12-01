
package tp.threads.runnable;

public class TwoTask implements Runnable {

    private String message;

    // Constructeur
    public TwoTask(String message) {
        this.message = message;
    }

    // Travail exécuté par le thread
    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            // Récupérer le nom du thread courant
            String threadName = Thread.currentThread().getName();

            System.out.println(
                threadName + " : " + message + " (" + i + ")"
            );

            try {
                Thread.sleep(500);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
