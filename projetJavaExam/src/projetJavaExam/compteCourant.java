package projetJavaExam;

import java.time.LocalDate;

public class compteCourant extends Compte{

	public compteCourant(int numeroCompte, int idClient, double solde) {
		super(numeroCompte, idClient, solde);
		
	}

	@Override
	public String getTypeCompte() {
		
		return "COURANT";
	}

	

}
