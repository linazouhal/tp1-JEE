package exercice4;

public class test {

	public static void main(String[] args) {
		utilisateur u1=new utilisateur("lina");
		utilisateur u2=new utilisateur("ahmed");
		utilisateur u3=new utilisateur("sara");
		
		System.out.println("Nombre total d'utilisateurs créés : " +
				utilisateur.getCompteurUtilisateurs());
	}

}
 