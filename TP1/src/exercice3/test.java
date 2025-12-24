package exercice3;

public class test {

	public static void main(String[] args) {
		Article a1=new Article("stylo",10);
		Article a2=new Article("trousse",90);
		Article a3=new Article("cahier",64);
        Panier p=new Panier();
        p.ajouterArticle(a1);
        p.ajouterArticle(a2);
        p.ajouterArticle(a3);
        p.afficherPanier();
        System.out.println("le prix total:"+p.calculerTotal());
        
	}

}
 