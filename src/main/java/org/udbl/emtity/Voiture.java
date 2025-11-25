package org.udbl.emtity;

public class Voiture extends vehicule {

    private int nbPorte;

    public Voiture(String marque, int annee, String model, String immatriculation, double kilometrage) {
        super(marque, annee, model, immatriculation, kilometrage);
        this.nbPorte = nbPorte;
    }

    public int getNbPages() {
        return nbPorte;
    }

    public void setNbPages(int nbPages) {
        this.nbPorte = nbPages;
    }

    @Override // Elle indique que la méthode que tu écris remplace (override) une méthode de la classe parente.
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Nombre de porte : " + nbPorte);
        System.out.println("-----------------------------");
    }
}
