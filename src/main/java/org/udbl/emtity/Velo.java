package org.udbl.emtity;

public class Velo extends vehicule {

    private int typeFrein;

    public Velo(String marque, int annee, String model, String immatriculation, double kilometrage) {

        super(marque, annee, model, immatriculation, kilometrage);
        this.typeFrein = typeFrein;
    }

    public int getTypeFrein() {
        return typeFrein;
    }

    public void setDureeMinutes(int typeFrein) {
        this.typeFrein = typeFrein;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("type frein : " + typeFrein );
        System.out.println("-----------------------------");
    }
}
