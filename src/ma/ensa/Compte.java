package ma.ensa;

public class Compte {

    private double solde = 0;

    private EtatCompte etat;

    private EtatTransitionManager manager;

    public Compte(EtatTransitionManager manager) {

        this.manager = manager;

        this.etat = new CompteNormal();
    }

    public void deposer(double montant) {

        solde = etat.deposer(solde, montant);

        manager.verifierTransition(this);
    }

    public void retirer(double montant) {

        solde = etat.retirer(solde, montant);

        manager.verifierTransition(this);
    }

    public double getSolde() {
        return solde;
    }

    public EtatCompte getEtat() {
        return etat;
    }

    public void setEtat(EtatCompte etat) {
        this.etat = etat;
    }

    public String getEtatName() {
        return etat.getClass().getSimpleName();
    }
}