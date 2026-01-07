import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    static void main() {
        Moto moto = null;
        Voiture voiture = null;
        Camion camion = null;
        try {
            moto = new Moto("Yamaha", "TT", "Rouge", 3000, 50);
            voiture = new Voiture("Mazda", "RX-8", "Noire", 45000, "Sport");
            camion = new Camion("Renault", "PouetPouet", "Vert", 70000, 35);
        } catch (VehiculeException e) {
            throw new RuntimeException(e);
        }

        List<Vehicule> vehicules = new ArrayList<>();

        Concession concession = new Concession("Renault");
        try {
            concession.ajouterVehicule(moto);
            concession.ajouterVehicule(voiture);
            concession.ajouterVehicule(camion);
        } catch (VehiculeException e) {
            throw new RuntimeException(e);
        }

        concession.getVehicules().forEach(IO::println);
        try {
            concession.augmentation(20, "moto");
            concession.getVehicules().forEach(IO::println);
            concession.reduction(10);
            concession.getVehicules().forEach(IO::println);
            concession.augmentation(50);
        } catch (VehiculeException e) {
            throw new RuntimeException(e);
        }


        concession.getVehicules().forEach(IO::println);

        try {
            IO.println("mazda");
            Optional<Vehicule> mazda = concession.getVehicule("mazda");
            IO.println("cocotte");
            Optional<Vehicule> cocotte = concession.getVehicule("cocotte");
        } catch (VehiculeException e) {
            IO.println(e.getMessage());
        }
    }
}
