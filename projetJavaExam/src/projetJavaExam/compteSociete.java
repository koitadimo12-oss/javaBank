package projetJavaExam;

import java.time.LocalDate;

public class compteSociete extends Compte{

	public compteSociete(int numeroCompte, int idClient, double solde) {
		super(numeroCompte, idClient, solde);
		
	}

	@Override
	public String getTypeCompte() {
		
		return "SOCIETE";
	}

	

}
