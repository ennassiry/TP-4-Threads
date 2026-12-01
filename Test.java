
package tp.threads.communication;

public class Test {

    public static void main(String[] args) {

        // Creer un compte partage
        Customer c = new Customer();

        // Thread 1 : effectuer un retrait
        Thread t1 = new Thread(() -> {

            c.withdraw(15000);

        }, "Withdraw-Thread");

        // Thread 2 : effectuer un depot
        Thread t2 = new Thread(() -> {

            c.deposit(10000);

        }, "Deposit-Thread");

        // Demarrer les deux threads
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

        // Afficher le resultat final
        System.out.println("---------------------------");

        System.out.println(
            "Solde final : " + c.getAmount()
        );

        System.out.println("Tous les threads ont termine.");
    }
}
