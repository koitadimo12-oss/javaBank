package projetJavaExam;


	import java.io.*;
	import java.util.*;

	public class fichiersUtils {

	    public static List<String> lireFichier(String nom) {
	        List<String> lignes = new ArrayList<>();

	        try (BufferedReader br = new BufferedReader(new FileReader(nom))) {
	            String ligne;
	            while ((ligne = br.readLine()) != null) {
	                lignes.add(ligne);
	            }
	        } catch (IOException e) {
	            System.out.println("Erreur lecture fichier : " + nom);
	        }

	        return lignes;
	    }

	    public static void ajouterLigne(String nom, String ligne) {
	        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nom, true))) {
	            bw.write(ligne);
	            bw.newLine();
	        } catch (IOException e) {
	            System.out.println("Erreur écriture fichier : " + nom);
	        }
	    }
}
