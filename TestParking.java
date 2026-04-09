package tp3;
public class TestParking {
	public static void main(String[] args) {
		Vehicule []v=new Vehicule[4];
		v[0]=new Voiture("24535|A|38","Honda",4);
		v[1]=new Voiture("56476|A|26","Audi",3);
		v[2]=new Moto("04563|86|","Sanya",true);
		v[3]=new Camion("54673|A|38|","Volvo",100.0);
		for(int i=0;i<v.length;i++) {
			v[i].stationner();
			v[i].afficher();
			System.out.println();
		}
		System.out.println("véhicules de type Voiture :");
		for(int i=0;i<v.length;i++) {
			if(v[i] instanceof Voiture) {
				((Voiture) v[i]).afficher();
				System.out.println();
			}
		}
		Vehicule x= new Moto("11C22","Yamaha",true);
		//Voiture v1=(Voiture) x;
		//System.out.println("Downcasting réussi");
		
		//la Version corrigée
		if(x instanceof Voiture) {
			Voiture v1=(Voiture) x;
			System.out.println("Downcasting réussi");
		}
		else {
			System.out.println("Downcasting impossible");
		}
		

	}

}
