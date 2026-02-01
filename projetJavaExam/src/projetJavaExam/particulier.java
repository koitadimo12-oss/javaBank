package projetJavaExam;

public class particulier extends Clients {

	  public particulier(String nom, String prenom, double revenus, int age) {
	        super(nom, prenom, revenus, age);
	    }

	    @Override
	    public String getType() {
	        return "PARTICULIER";
	    }
}
