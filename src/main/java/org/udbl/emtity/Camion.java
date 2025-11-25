package org.udbl.emtity;

public class Camion extends vehicule {

    private int capaciteCharge;

    public Camion(String marque, int annee, String model, int immatriculation, double kilometrage) {

        super(marque, annee, model,immatriculation, kilometrage);
        this.capaciteCharge = capaciteCharge;
    }

    public int getNumeroEdition() {
        return capaciteCharge;
    }

    public void setCapaciteCharge(int capaciteCharge) {
        this.capaciteCharge = capaciteCharge;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("capaciteCharge : " + capaciteCharge);
        System.out.println("-----------------------------");
    }
}
