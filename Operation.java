
package tp.threads.compte;

public class Operation extends Thread {

    private final Compte compte;

    // Constructeur
    public Operation(String nom, Compte c) {

        super(nom);

        compte = c;
    }

    // Travail execute par chaque thread
    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            // Generer un montant aleatoire
            int i = (int) (Math.random() * 10000);

            // Effectuer une operation nulle
            compte.operationNulle(i);

            // Recuperer le solde
            int s = compte.getSolde();

            // Verifier la coherence du compte
            if (s != 0) {

                System.out.println(
                    "\n" + getName() + " : ** solde = " + s
                );

                return;
            }
        }
    }

    // Methode principale
    public static void main(String[] args) {

        // Creer un compte partage
        Compte c = new Compte();

        // Creer et demarrer 20 threads
        for (int i = 0; i < 20; i++) {

            String nom = "" + (char) ('A' + i);

            Operation op = new Operation(nom, c);

            op.start();
        }
    }
}
