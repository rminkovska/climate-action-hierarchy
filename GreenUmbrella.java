//Invariante: Ein „grünen Schirm“ nutzt eine in Kübel wachsende Pflanze(PlandBased), kühlt mit Wasserverdunstung (EvaporativeCooling),
// die Temperatur im Nahbereich bleibt die gleiche (warmer() == 0.0) und ist auf einen betroffenen Bereich (area()) begrenzt
//Invariante: area, precondition, expectations sind nicht leer/ null; costs >= 0.0, consumption > 0.0, cooler > 0.0 (keine NaN/Infinity-Werte)
//Server-History-Constraint: Nach der Erzeugung bleiben alle Eigenschaften/ Rückgabewerte des Objekts unverändert
public class GreenUmbrella implements EvaporativeCooling, ImmediateAction, PlantBased{

    private final String area;
    private final String precondition;
    private final String expectations;
    private final double costs;
    private final double consumption;
    private final double cooler;

    //Vorbedingung: area, precondition, expectations sind nicht leer/ null; costs >= 0.0, consumption > 0.0, cooler > 0.0
    public GreenUmbrella(String area, String precondition, String expectations,
                         double costs, double consumption, double cooler){
        this.area = area;
        this.precondition = precondition;
        this.expectations = expectations;
        this.costs = costs;
        this.consumption = consumption;
        this.cooler = cooler;
    }

    @Override
    public double consumption() {
        return this.consumption;
    }

    @Override
    public double cooler() {
        return this.cooler;
    }

    //Nachbedingung: gibt immer 0.0 zurück
    @Override
    public double warmer() {
        return 0.0;
    }

    @Override
    public String area() {
        return this.area;
    }

    @Override
    public String precondition() {
        return this.precondition;
    }

    @Override
    public String expectations() {
        return this.expectations;
    }

    @Override
    public double costs() {
        return this.costs;
    }
}
