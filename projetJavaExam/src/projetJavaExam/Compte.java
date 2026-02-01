package projetJavaExam;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public abstract class Compte {

	protected int numeroCompte;
    protected int idClient;
    protected double solde;
    protected LocalDate dateOuverture;

    public Compte(int numeroCompte, int idClient, double solde) {
        this.numeroCompte = numeroCompte;
        this.idClient = idClient;
        this.solde = solde;
        this.dateOuverture = LocalDate.now();
    }

    public double getSolde() {
        return solde;
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        }
    }

    public boolean retirer(double montant) {
        if (montant > 0 && montant <= solde) {
            solde -= montant;
            return true;
        }
        return false;
    }

    public abstract String getTypeCompte();
}
	

	


