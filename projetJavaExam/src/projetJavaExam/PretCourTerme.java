package projetJavaExam;

import java.time.LocalDate;

public class PretCourTerme extends Pret {

	 public PretCourTerme(double montant, int dureeMois) {
	        super(montant, dureeMois);
	    }

	    @Override
	    public double getTaux() {
	        // taux par défaut (sera ajusté selon le client)
	        return 0.05;
	    }

	    @Override
	    public boolean estValide(Clients client, Compte compte) {

	        // durée entre 3 et 24 mois
	        if (dureeMois < 3 || dureeMois > 24) return false;

	        // plafond : 3 fois le solde
	        if (montant > compte.getSolde() * 3) return false;

	        return (client instanceof particulier || client instanceof societe);
	    }

	    // Méthode claire pour obtenir le taux réel
	    public double getTaux(Clients client) {
	        if (client instanceof societe) return 0.06;
	        return 0.05; // Particulier
	    }

	    // Mensualité correcte
	    public double calculerMensualite(Clients client) {
	        return (montant * (1 + getTaux(client))) / dureeMois;
	    }

}
