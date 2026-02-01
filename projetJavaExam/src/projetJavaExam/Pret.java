package projetJavaExam;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public abstract class Pret {

    protected double montant;
    protected int dureeMois;

    public Pret(double montant, int dureeMois) {
        this.montant = montant;
        this.dureeMois = dureeMois;
    }

    public abstract double getTaux();
    public abstract boolean estValide(Clients client, Compte compte);

    public double calculerMensualite() {
        return (montant * (1 + getTaux())) / dureeMois;
    }
	}

