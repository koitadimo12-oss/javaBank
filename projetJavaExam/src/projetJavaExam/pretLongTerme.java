package projetJavaExam;

import java.time.LocalDate;

public class pretLongTerme extends Pret {

	  private static final double TAUX = 0.07;

	    public pretLongTerme(double montant, int dureeMois) {
	        super(montant, dureeMois);
	    }

	    @Override
	    public double getTaux() {
	        return TAUX;
	    }

	    @Override
	    public boolean estValide(Clients client, Compte compte) {

	        if (!(client instanceof salarie)) return false;
	        if (dureeMois > 120) return false;

	        double mensualite = (montant * (1 + TAUX)) / dureeMois;

	        if (mensualite > client.getRevenus() / 3) return false;

	        int ageFin = client.getAge() + (dureeMois / 12);
	        return ageFin <= 60;
	    }

   

}
