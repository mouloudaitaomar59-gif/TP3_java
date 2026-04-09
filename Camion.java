package tp3;

public class Camion  extends Vehicule {
	private double chargeMax;

	public Camion(String maricule,String marque,double chargeMax) {
		super(maricule,marque);
		this.chargeMax=chargeMax;
		
	}
	public void stationner() {
		System.out.println("le camion se gare dans une zone pour vehicules lourds.");
	}
	public void afficher() {
		super.afficher();
		System.out.println("le charge de camion est :"+chargeMax);
	}
	


}
