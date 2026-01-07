import java.util.ArrayList;
import java.util.List;

public class EmpireMotorise {
    private String nom;
    private List<Concession> concessions;
    private int tresorerie;

    public EmpireMotorise(String nom) {
        this.nom = nom;
        this.concessions = new ArrayList<>();
        this.tresorerie = 0;
    }

    @Override
    public String toString() {
        return "EmpireMotorise{" +
                "nom='" + nom + '\'' +
                ", concessions=" + concessions +
                ", tresorerie=" + tresorerie +
                '}';
    }

    public int valeurEmpire() {
        int valeurEmpire = 0;
        if (!concessions.isEmpty()) {
            for (Concession c : concessions) {
                valeurEmpire += c.getTresorerie();
                if (!c.getVehicules().isEmpty()) {
                    for (Vehicule v : c.getVehicules()) {
                        valeurEmpire += v.getPrix();
                    }
                }
            }
        }
        return valeurEmpire;
    }

    public void deplacerStock(Concession aVider, Concession aRemplir) {
        if (aVider != null && aRemplir != null) {
            if (!aVider.getVehicules().isEmpty()) {
                for (Vehicule v : aVider.getVehicules()) {
                    try {
                        aRemplir.ajouterVehicule(v);
                    } catch (VehiculeException e) {
                        IO.println(e.getMessage());
                    }
                }
                aVider.getVehicules().clear();
            } else {
                IO.println("Aucun véhicule à déplacer.");
            }
        }
    }

    public String getNom() {
        return nom;
    }

    public List<Concession> getConcessions() {
        return concessions;
    }

    public void ajouterConcession(Concession concession) {
        if (concession != null) {
            concessions.add(concession);
        }
    }

    public void retirerConcession(Concession concession) {
        concessions.remove(concession);
    }

    public int getTresorerie() {
        return tresorerie;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
