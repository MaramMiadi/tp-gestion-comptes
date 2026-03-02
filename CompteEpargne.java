public class CompteEpargne extends Compte {

    private double tauxInteret;

    // constructeur
    public CompteEpargne(int id, String proprietaire, double solde, double tauxInteret) {

        super(id, proprietaire, solde);
        this.tauxInteret = tauxInteret;
    }

    // getters
    public double getTauxInteret() {
        return tauxInteret;
    }

    // setters
    public void setTauxInteret(double tauxInteret) {
        this.tauxInteret = tauxInteret;
    }

    // calcul interets
    public double calculerInterets() {
         return getSolde() * tauxInteret / 100;
    }

    @Override
    public String toString() {

        return super.toString() +
                ", tauxInteret=" + tauxInteret;
    }
}