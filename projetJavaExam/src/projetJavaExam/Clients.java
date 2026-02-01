package projetJavaExam;

public abstract class Clients {
	protected static int compteur = 1; // Générateur d'ID automatique

    protected int idClient;
    protected String nom;
    protected String prenom;
    protected double revenus;
    protected int age;

    public Clients(String nom, String prenom, double revenus, int age) {
        this.idClient = compteur++;   // ID généré automatiquement
        this.nom = nom;
        this.prenom = prenom;
        this.revenus = revenus;
        this.age = age;
    }

    public int getIdClient() {
        return idClient;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public double getRevenus() {
        return revenus;
    }

    public int getAge() {
        return age;
    }

    public abstract String getType();
}

	


