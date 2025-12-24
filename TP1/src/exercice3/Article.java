package exercice3;

public class Article {
private String nom;
protected double prix;
public Article(String n,double p) {
	this.nom=n;
	this.prix=p;
};
public void tostring() {
	System.out.println("le nom:"+this.nom+" "+"le prix:"+this.prix);
};
}
