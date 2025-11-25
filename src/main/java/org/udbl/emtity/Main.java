package org.udbl.emtity;

public class Main {
    public static void main(String[] args){
        vehicule veh1 = new vehicule("audi", 60, "yyy","0123456789",000);

        System.out.println("==============================================");
        System.out.println("      SYSTÈME DE GESTION DE PARC     ");
        System.out.println("==============================================\n");

        System.out.println("*************** VEHICULE ***************");
        vehicule veh1 = new vehicule("Audi", 60, "yyy", 0123456789, 012);
        veh1.afficherInfos();

        System.out.println("*************** VOITURE ***************");
        Voiture Voiture = new Voiture("L001", 777, "Victor Hugo", 1862, 012);
        Voiture.afficherInfos();

        System.out.println("*************** CAMION ***************");
        Camion Cam = new Camion("M101", 1990, "xxx", 0000, 000);
        Cam.afficherInfos();

        System.out.println("*************** MOTO ***************");
        Moto Moto = new Moto("J400", "Le Monde", "Rédaction", 2044, 045);
        Moto.afficherInfos();

        System.out.println("*************** VELO ***************");

        Velo Velo = new Velo(("J400", 00, "Rédaction", 2024, 021);
        Velo.afficherInfos();


        System.out.println("==============================================");
        System.out.println("               FIN DE L'AFFICHAGE             ");
        System.out.println("==============================================");


    
    }
}
