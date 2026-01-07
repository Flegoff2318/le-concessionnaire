public abstract class Vehicule {
    protected String marque;
    protected String modele;
    protected String couleur;
    protected int prix;

    public Vehicule() {
    }

    public Vehicule(String marque, String modele, String couleur, int prix) throws VehiculeException {
        if (prix < 0)
            throw new VehiculeException("Le prix ne peux pas être négatif.");
        if (marque.isBlank())
            throw new VehiculeException("La marque doit être renseignée");
        if (modele.isBlank())
            throw new VehiculeException("Le Modèle doit être renseigné.");
        if (couleur.isBlank())
            throw new VehiculeException("La couleur doit être renseignée.");
        this.marque = marque;
        this.modele = modele;
        this.couleur = couleur;
        this.prix = prix;
    }


    @Override
    public String toString() {
        return "Vehicule{" +
                "marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", couleur='" + couleur + '\'' +
                ", prix=" + prix +
                '}';
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public String getCouleur() {
        return couleur;
    }

    public int getPrix() {
        return prix;
    }

    public void setCouleur(String couleur) throws VehiculeException {
        if(couleur.isBlank())
            throw new VehiculeException("La couleur doit être renseignée.");
        this.couleur = couleur;
    }

    public void setPrix(int prix) throws VehiculeException {
        if(prix<0)
            throw new VehiculeException("Le prix ne peut pas être négatif");
        this.prix = prix;
    }

    public void setMarque(String marque) throws VehiculeException {
        if(marque.isBlank())
            throw new VehiculeException("La marque doit être renseignée.");
        this.marque = marque;
    }

    public void setModele(String modele) throws VehiculeException {
        if(modele.isBlank())
            throw new VehiculeException("Le modèle doit être renseigné.");
        this.modele = modele;
    }
}
