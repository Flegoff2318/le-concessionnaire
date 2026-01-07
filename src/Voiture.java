public class Voiture extends Vehicule {
    private String type;

    public Voiture(String type) {
        this.type = type;
    }

    public Voiture(String marque, String modele, String couleur, int prix, String type) throws VehiculeException {
        super(marque, modele, couleur, prix);
        this.type = type;
    }

    @Override
    public String toString() {
        return super.toString() + "\nVoiture{" +
                "type='" + type + '\'' +
                '}';
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
