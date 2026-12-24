//Invariante: Dauerhafter Grünraum städtischen Bereich (PermanentAction über Shadowing), nutzt Pflanzen(PlantBased), beschattet menschliche Aufenthaltsräume (Shadowing) und kühlt
// durch Verdunstung über Blätter (EvaporativeCooling), bindet kein CO2 (kein CO2Binding)
//Server-History-Constraint: Nach der Erzeugung bleiben alle Eigenschaften/Rückgabewerte des Objekts unverändert
public class UrbanLandscaping implements EvaporativeCooling, PlantBased, Shadowing {

    private final String area;
    private final String precondition;
    private final String expectations;
    private final double costs;
    private final double consumption;
    private final double cooler;
    private final double transparency;
    private final int duration;
    private final double annualCosts;

    //Vorbedingung: Strings sind nicht leer/ null; consumption > 0.0, 0.0 < transparency <= 1.0, cooler > 0.0, duration >= 1, annualCosts > 0.0, costs >= 0.0 (keine NaN/Infinity-Werte)
    public UrbanLandscaping(String area, String precondition, String expectations,
                            double costs, int duration, double annualCosts,
                            double consumption, double cooler, double transparency ) {
        this.area = area;
        this.consumption = consumption;
        this.transparency = transparency;
        this.cooler = cooler;
        this.duration = duration;
        this.annualCosts = annualCosts;
        this.precondition = precondition;
        this.expectations = expectations;
        this.costs = costs;
    }


    @Override
    public double consumption() {
        return consumption;
    }

    @Override
    public double transparency() {
        return transparency;
    }

    @Override
    public double cooler() {
        return cooler;
    }

    //Nachbedingung: gibt immer 0.0 zurück
    @Override
    public double warmer() {
        return 0.0;
    }

    @Override
    public String area() {
        return area;
    }

    @Override
    public int duration() {
        return duration;
    }

    @Override
    public double annualCosts() {
        return annualCosts;
    }

    @Override
    public String precondition() {
        return precondition;
    }

    @Override
    public String expectations() {
        return expectations;
    }

    @Override
    public double costs() {
        return costs;
    }
}
