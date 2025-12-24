package Vehicule.veh;

public class Voiture {
	private String marque;
	private String modele;
	private int annee;
	public Voiture(String ma,String mo,int an) {
		this.marque=ma;
		this.modele=mo;
		this.annee=an;
	};
	public void afficherDetails() {
		System.out.println("la marque:"+this.marque+""+this.modele+",Annee:"+this.annee);
	};
	public String getmarque() {
		return this.marque;
	};
	public void setmarque(String ma) {
		this.marque=ma;
	};
	public String getmodele() {
		return this.modele;
	};
	public void setmodele(String mo) {
		this.modele=mo;
	};
	public int getannee() {
		return this.annee;
	};
	public void setannee(int an) {
		this.annee=an;
	};
}
