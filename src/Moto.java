public class Moto extends Vehicule {
    private int cylindree;

    public Moto(int cylindree) {
        this.cylindree = cylindree;
    }

    public Moto(String marque, String modele, String couleur, int prix, int cylindree) throws VehiculeException {
        super(marque, modele, couleur, prix);
        this.cylindree = cylindree;
    }

    @Override
    public String toString() {
        return super.toString() + "\nMoto{" +
                "cylindree=" + cylindree +
                '}';
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }
}
