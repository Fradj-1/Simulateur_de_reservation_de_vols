public abstract class CompagnieAerienne {
    private String nom ;


    public CompagnieAerienne(String nom) {
        this.nom = nom;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public abstract Double calculerTarif() ;



}
