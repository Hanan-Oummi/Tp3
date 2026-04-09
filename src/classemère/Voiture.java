package classemère;

	public class Voiture extends Vehicule {
		private int nbPortes;
		public Voiture(String matricule, String marque, int nbPortes) {
			super(matricule, marque);
			this.nbPortes = nbPortes;
		}
		public void Stationner() {
			System.out.println("La voiture se gare dans une place standard");
		}
		public void afficher() {
			super.afficher();
			System.out.println("Nombre de portes: " + nbPortes);
		}
	}
