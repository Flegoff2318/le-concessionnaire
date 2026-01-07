import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Concession {
    private String nom;
    private List<Vehicule> vehicules;
    private int tresorerie;

    public Concession(String nom) {
        this.nom = nom;
        this.vehicules = new ArrayList<>();
        tresorerie = 0;
    }

    public void ajouterVehicule(Vehicule nouveauVehicule) throws VehiculeException{
        if(nouveauVehicule.getPrix()<0)
            throw new VehiculeException("Le prix ne peux pas être négatif.");
        if(nouveauVehicule.getMarque().isBlank())
            throw new VehiculeException("La marque doit être renseignée");
        if(nouveauVehicule.getModele().isBlank())
            throw new VehiculeException("Le Modèle doit être renseigné.");
        if(nouveauVehicule.getCouleur().isBlank())
            throw new VehiculeException("La couleur doit être renseignée.");
        this.vehicules.add(nouveauVehicule);
    }

    public int getNombreVehicules() {
        return vehicules.size();
    }

    public void inventaire() {
        if (vehicules.isEmpty()) {
            IO.println("Aucun véhicule dans la concession.");
        } else {
            IO.println("Inventaire des véhicules de la concession : ");
            for (Vehicule v : vehicules) {
                IO.println(v);
            }
        }
    }

    public int getValeurStock() {
        int valeurStock = 0;
        if (!vehicules.isEmpty()) {
            for (Vehicule v : vehicules) {
                valeurStock += v.getPrix();
            }
        }
        return valeurStock;
    }

    public void vendre(int i) {
        try {
            Vehicule v = vehicules.get(i);
            tresorerie += v.getPrix();
            vehicules.remove(v);
        } catch (IndexOutOfBoundsException e) {
            IO.println("Le véhicule n'éxiste pas.");
        }
    }

    public int nombreTypeVehicule(String type) {
        int nombreTypeVehicule = 0;
        for (Vehicule v : vehicules) {
            if (v.getClass().getName().equalsIgnoreCase(type)) {
                nombreTypeVehicule += 1;
            }
        }
        return nombreTypeVehicule;
    }

    public void reduction(int pourcentage) throws VehiculeException {
        if (!vehicules.isEmpty()) {
            for (Vehicule v : vehicules) {
                v.setPrix((int) (v.getPrix() * (1.0 - (double) pourcentage / 100.0)));
            }
        }
    }

    public void reduction(int pourcentage, String type) throws VehiculeException {
        if (!vehicules.isEmpty()) {
            for (Vehicule v : vehicules) {
                if (v.getClass().getName().equalsIgnoreCase(type)) {
                    v.setPrix((int) (v.getPrix() * (1.0 - (double) pourcentage / 100.0)));
                }
            }
        }
    }

    public void augmentation(int pourcentage) throws VehiculeException {
        if (!vehicules.isEmpty()) {
            for (Vehicule v : vehicules) {
                v.setPrix((int) (v.getPrix() * (1.0 + ((double) pourcentage / 100.0))));
            }
        }
    }

    public void augmentation(int pourcentage, String type) throws VehiculeException {
        if (!vehicules.isEmpty()) {
            for (Vehicule v : vehicules) {
                if (v.getClass().getName().equalsIgnoreCase(type)) {
                    v.setPrix((int) (v.getPrix() * (1.0 + ((double) pourcentage / 100.0))));
                }
            }
        }
    }

    public void liquidationMarque(String marque) {
        if (!vehicules.isEmpty()) {
            List<Vehicule> vehiculesAVendre = new ArrayList<>();
            for (Vehicule v : vehicules) {
                if (v.getMarque().equalsIgnoreCase(marque)) {
                    this.tresorerie += v.getPrix();
                    vehiculesAVendre.add(v);
                }
            }
            vehicules.removeAll(vehiculesAVendre);
        }
    }

    public Optional<Vehicule> getVehicule(String marque) throws VehiculeException {
        return Optional.of(vehicules.stream()
                .filter(v -> v.getMarque().equalsIgnoreCase(marque))
                .findFirst()
                .orElseThrow(()-> new VehiculeException("Aucun véhicule de la marque demandée.")));
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getTresorerie() {
        return tresorerie;
    }
}
