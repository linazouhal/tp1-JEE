package exercice3;

public class Panier {
private Article[] articles;
private int nombrearticles; 
public Panier() {
	this.nombrearticles=0;
	this.articles=new Article[5];
	for(int i=0;i<5;i++) {
		this.articles[i]=new Article("",0);
	}
};
public void ajouterArticle(Article a) {
	if(this.nombrearticles<5) {
		this.articles[this.nombrearticles]=a;
		System.out.println("article ajoute");
		this.nombrearticles++;
	}
	else {
		System.out.println("panier plein");
	}
}
public int calculerTotal() {
	int t=0;
	for(int i=0;i<5;i++) {
		t+=this.articles[i].prix;
	}
	return t;
}
public void afficherPanier() {
	for(int i=0;i<this.nombrearticles;i++) {
		this.articles[i].tostring();
	}
}

}
