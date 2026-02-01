package projetJavaExam;

public class salarie extends Clients{
	


    public salarie(String nom, String prenom, double salaire, int age) {
        super(nom, prenom, salaire, age);
    }

    @Override
    public String getType() {
        return "SALARIE";
    }

	
}
