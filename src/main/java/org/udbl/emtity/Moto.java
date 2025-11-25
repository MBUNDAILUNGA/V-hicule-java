package org.udbl.emtity;

public class Moto extends vehicule {

    private String cylindre;

    public Moto(String marque, int annee, String model, String immatriculation, double kilometrage) {

        super(marque, annee, model, immatriculation, kilometrage);
        this.cylindre = cylindre;
    }

    public String getCylindre() {
        return cylindre;
    }

    public void setCylindre(String cylindre) {
        this.cylindre = cylindre;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Type cylindre : " + cylindre);
        System.out.println("-----------------------------");
    }
}
