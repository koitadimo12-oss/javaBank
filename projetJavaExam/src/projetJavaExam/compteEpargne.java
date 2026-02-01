package projetJavaExam;

import java.time.LocalDate;

public class compteEpargne extends Compte {

	private static final double TAUX_INTERET = 0.05;

    public compteEpargne(int numeroCompte, int idClient, double solde) {
        super(numeroCompte, idClient, solde);
    }

    public void appliquerInteret() {
        solde += solde * TAUX_INTERET;
    }

    @Override
    public String getTypeCompte() {
        return "EPARGNE";
    }
}
