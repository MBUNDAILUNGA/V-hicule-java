package org.udbl.emtity;

import org.udbl.interfaces.IVehicule;

public abstract class vehicule implements IVehicule{}
public class Vehicule {
    protected String marque;
    protected int annee;
    protected String model;
    protected String immatriculation;
    protected double kilometrage;

    public Vehicule(String marque, int annee, String model, String immatriculation, double kilometrage){
        this.marque = marque;
        this.annee = annee;
        this.model = model;
        this.immatriculation = immatriculation;
        this.kilometrage = kilometrage;
    }
    public Vehicule(String d008, String randomAccessMemories, String s, int i, boolean b, int i1){

    }
    public void setMarque(String marque){
        this.marque = marque;
    }
    public void setAnnee(int annee){
        this.annee = annee;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public void setKilometrage(double kilometrage) {
        this.kilometrage = kilometrage;
    }
    public String getMarque(){
        return this.marque;
    }

    public int getAnnee() {
        return this.annee;
    }

    public String getModel() {
        return this.model;
    }

    public double getKilometrage() {
        return this.kilometrage;
    }

    public String getImmatriculation() {
        return this.immatriculation;
    }
    @Override

    public void afficherInfos(){
        System.out.println("Marque : " + marque);
        System.out.println("Année : " + annee);
        System.out.println("Model : " + model);
        System.out.println("kilometrage : " +kilometrage);
        System.out.println("Immatriculation : " + immatriculation);
        System.out.println("______________________");

    }
}

