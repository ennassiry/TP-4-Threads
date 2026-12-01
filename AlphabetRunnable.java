
package tp.threads.runnable;

public class AlphabetRunnable implements Runnable {

    @Override
    public void run() {

        for (char lettre = 'A'; lettre <= 'Z'; lettre++) {

            System.out.print(
                Thread.currentThread().getName() + ":" + lettre + " "
            );

            try {
                Thread.sleep(10);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println();
    }
}
