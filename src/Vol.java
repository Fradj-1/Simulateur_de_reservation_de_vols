import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Vol {
    private  int id ;
    private String origine ;
    private String destination ;
    private LocalDate date ;
    private LocalTime heure ;
    private CompagnieAerienne compagnie ;
    private int    placesDisponibles ;
    private List<Observateur> observateurs  =  new ArrayList<Observateur>();


    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }
    public LocalTime getHeure() {
        return heure;
    }
    public CompagnieAerienne getCompagnie() {
        return compagnie;
    }
    public int getPlacesDisponibles() {
        return placesDisponibles;
    }
    public String getOrigine() {
        return origine;
    }
    public String getDestination() {
        return destination;
    }
    public List<Observateur> getObservateurs() {
        return observateurs;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public void setHeure(LocalTime heure) {
        this.heure = heure;
    }
    public void setOrigine(String origine) {
        this.origine = origine;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public void setPlacesDisponibles(int placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }
    public void setObservateurs(List<Observateur> observateurs) {
        this.observateurs = observateurs;
    }




}

