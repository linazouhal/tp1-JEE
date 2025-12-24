package exercice4;

public class utilisateur {
private String nom;
private static int compteurUtilisateur=0;
public utilisateur(String n) {
	this.nom=n;
	this.compteurUtilisateur++;
}
public static int getCompteurUtilisateurs() {
	return compteurUtilisateur;
}
}
