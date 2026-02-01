package projetJavaExam;

public class societe extends Clients{

	    public societe(String nom, String prenom, double revenus) {
	        super(nom, prenom, revenus, 0); // âge non utilisé
	    }

	    @Override
	    public String getType() {
	        return "SOCIETE";
	    }

}
