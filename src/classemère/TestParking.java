package classemère;

public class TestParking {
		public static void main(String[]args) {
			Vehicule[]v = new Vehicule[4];
			v[0] = new Voiture("AA22","Dacia" ,4);
			v[1] = new Voiture("BB11","Toyota" ,2);
			v[2] = new Moto("CC77","Yamaha" ,true);
			v[3] = new Camion("DD33","volv",1000);
			for(int i=0; i<v.length; i++) {
				v[i].stationner();
				v[i].afficher();
			}
			System.out.println("Seulement les voitures");
			for(int i=0; i<v.length; i++) {
				if(v[i] instanceof Voiture) {
					v[i].afficher();
				}
			}
	
	 Vehicule x = new Moto("11C22", "Yamaha", true);
	 
	 if (x instanceof Voiture) {
         System.out.println("Downcasting réussi !");
     } else {
         System.out.println("Erreur : impossible de convertir Moto en Voiture");
     }


   }
	
 }
