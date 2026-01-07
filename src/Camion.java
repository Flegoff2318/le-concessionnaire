public class Camion extends Vehicule {
    private int PTAC;

    public Camion(int PTAC) {
        this.PTAC = PTAC;
    }

    public Camion(String marque, String modele, String couleur, int prix, int PTAC) throws VehiculeException {
        super(marque, modele, couleur, prix);
        this.PTAC = PTAC;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCamion{" +
                "PTAC=" + PTAC +
                '}';
    }

    public int getPTAC() {
        return PTAC;
    }

    public void setPTAC(int PTAC) {
        this.PTAC = PTAC;
    }
}
