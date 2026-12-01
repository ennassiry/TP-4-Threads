
package tp.threads.communication;

public class Customer {

    private int amount = 10000;

    // Methode pour retirer de l'argent
    public synchronized void withdraw(int amount) {

        System.out.println(
            Thread.currentThread().getName() + " : going to withdraw..."
        );

        // Verifier si le solde est insuffisant
        while (this.amount < amount) {

            System.out.println(
                "Less balance; waiting for deposit..."
            );

            try {

                // Attendre un depot
                wait();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                return;
            }
        }

        // Effectuer le retrait
        this.amount -= amount;

        System.out.println("withdraw completed...");

        System.out.println("Solde actuel : " + this.amount);
    }

    // Methode pour deposer de l'argent
    public synchronized void deposit(int amount) {

        System.out.println(
            Thread.currentThread().getName() + " : going to deposit..."
        );

        // Ajouter le montant au solde
        this.amount += amount;

        System.out.println("deposit completed...");

        System.out.println("Solde actuel : " + this.amount);

        // Reveiller un thread en attente
        notify();
    }

    // Recuperer le solde
    public synchronized int getAmount() {

        return amount;
    }
}
