public class Reservation {
    private String id ;
    private Passager passager ;
    private Vol vol ;
    private String statut ;

    public Reservation( String id , Passager passager , Vol vol , String statut ) {
        this.id = id;
        this.passager = passager;
        this.vol = vol;
        this.statut = statut;

    }

    public String getId() {
        return id;
    }
    public Passager getPassager() {
        return passager;
    }
    public Vol getVol() {
        return vol;
    }
    public String getStatut () {
        return statut;
    }
    public void setPassager(Passager passager) {
        this.passager = passager;
    }
    public void setVol(Vol vol) {
        this.vol = vol;
    }
    public void setStatut (String statut ) {
        this.statut = statut;
    }

    public void setId(String id) {
        this.id = id;
    }
    public void confirmer() {

    }

    public void annuler () {

    }
}
