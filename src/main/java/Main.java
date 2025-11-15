
public class Main {
    public static void main(String[] args){
        Vehicule veh1 = new Vehicule ("audi", 60, "yyy","0123456789",000);



        veh1.setMarque("Porsche");
        veh1.description();
        veh1.setAnnee(1931);
        veh1.description();
        veh1.setModel("Cayenne");
        veh1.description();
        veh1.setKilometrage(100);
        veh1.description();
        veh1.setImmatriculation("0000");
        veh1.description();

        System.out.println(veh1.getMarque());
        System.out.println(veh1.getAnnee());
        System.out.println(veh1.getModel());
        System.out.println(veh1.getKilometrage());
        System.out.println(veh1.getImmatriculation());
    
    }
}
