
package tp.threads.gare;

public class Train extends Thread {

    private final Gare gare;

    private final long delaiArrivee;

    private final long delaiStation;

    private final int places;

    // Constructeur
    public Train(Gare gare, int places,
                 long arriveeMs, long stationMs) {

        this.gare = gare;

        this.places = places;

        this.delaiArrivee = arriveeMs;

        this.delaiStation = stationMs;
    }

    // Execution du train
    @Override
    public void run() {

        try {

            // 1. Attendre avant l'arrivee
            System.out.println("Le train est en route...");

            Thread.sleep(delaiArrivee);

            // 2. Signaler l'arrivee
            gare.arriveeTrain(places);

            // 3. Rester a la gare
            Thread.sleep(delaiStation);

            // 4. Signaler le depart
            gare.departTrain();

        } catch (InterruptedException e) {

            System.out.println("Le train a ete interrompu.");

            Thread.currentThread().interrupt();
        }
    }
}
