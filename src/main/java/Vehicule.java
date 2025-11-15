import java.time.LocalDate;

public class Vehicule {
    private String marque;
    private int annee;
    private String model;
    private String immatriculation;
    private double kilometrage;

    public Vehicule(String marque, int annee, String model, String immatriculation, double kilometrage){
        this.marque = marque;
        this.annee = annee;
        this.model = model;
        this.immatriculation = immatriculation;
        this.kilometrage = kilometrage;
    }
    public Vehicule(){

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

    public void description(){
        System.out.println("Marque : " +this.marque);
        System.out.println("Année : " +this.annee);
        System.out.println("Model : " +this.model);
        System.out.println("kilometrage : " +this.kilometrage);
        System.out.println("Immatriculation : " +this.immatriculation);
        System.out.println("______________________");

    }
}

