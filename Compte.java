
package tp.threads.compte;

public class Compte {

    private int solde = 0;

    // Ajouter de l'argent
    public synchronized void ajouter(int s) {

        solde += s;

        System.out.print(" ajoute " + s);
    }

    // Retirer de l'argent
    public synchronized void retirer(int s) {

        solde -= s;

        System.out.print(" retire " + s);
    }

    // Operation nulle : ajouter puis retirer le meme montant
    public synchronized void operationNulle(int s) {

        solde += s;

        System.out.print(" ajoute " + s);

        solde -= s;

        System.out.print(" retire " + s);
    }

    // Recuperer le solde
    public synchronized int getSolde() {

        return solde;
    }
}
