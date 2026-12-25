package ma.ensa;

public class CompteBloque implements EtatCompte {

    @Override
    public double deposer(double solde, double montant) {
        return solde + montant;
    }

    @Override
    public double retirer(double solde, double montant) {
        System.out.println("Retrait impossible : compte bloque !");
        return solde;
    }
}