import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class VolLowCost  extends  Vol{
    public VolLowCost(String id, String origine, String destination, LocalDate date, LocalTime heure, CompagnieAerienne compagnie, int placesDisponibles, List<Observateur> observateurs) {
        super(id, origine, destination, date, heure, compagnie, placesDisponibles, observateurs);
    }
}
