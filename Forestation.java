/*
Invariante (semantisch):

- Langfristige Aufforstung einer großen, zusammenhängenden Waldfläche ==> wird nie die ganze Erde umfassen ==> Untertyp von LocalAction und PermanentAction
- Bindet langfristig CO2 mittels Bäume (Pflanzen) ==> Untertyp von CO2Binding und PlantBased
- Kühlt die Temperatur durch Verdunstung mittels Blätter (Pflanzen) ==> Untertyp von EvaporateCooling und PlantBased
- Verbessert die Trinkwasserversorgung ==> Untertyp von Watersupply
- Kann nicht benutzt werden für Beschattung menschlicher Aufenthaltsräume  ==> kein Untertyp von Shadowing

Invariante (Wertebereiche):

- area nicht null und leer
- precondition nicht null und leer
- expectations nicht null und leer
- costs >= 0.0
- duration >= 1
- annualCosts > 0.0
- reduction > 0.0
- consumption  > 0.0
- cooler  > 0.0
- warmer == 0.0
- capacity  > 0.0
- forestationArea  > 0.0

Server-History-Constraint

- Alle Eigenschaften und Rückgabewerte des Objekts bleiben nach der Erzeugung unverändert (mit Ausnahme der Verkettungsreferenzen previous/next).
 */


public class Forestation implements CO2Binding, EvaporativeCooling, PlantBased, WaterSupply {

    private final String area;
    private final String precondition;
    private final String expectations;
    private final double costs;
    private final int duration;
    private final double annualCosts;
    private final double reduction;
    private final double consumption;
    private final double cooler;
    private final int capacity;
    private final double forestationArea;


    /**
     * PRE:
     * - area nicht null oder leer
     * - precondition,  expectations, area sind nicht null oder leer
     * - costs >= 0.0
     * - duration >= 1
     * - annualCosts > 0.0
     * - reduction > 0.0
     * - consumption  > 0.0
     * - cooler  > 0.0
     * - capacity  > 0.0
     * - forestationArea  > 0.0
     *
     * POST: Erzeugt ein neues Forestation-Objekt mit den angegebenen Eigenschaften.
     */
    public Forestation(String area, String precondition, String expectations,
                       double costs, int duration, double annualCosts,
                       double reduction, double consumption, double cooler,
                       int capacity, double forestationArea) {
        this.area = area;
        this.precondition = precondition;
        this.expectations = expectations;
        this.costs = costs;
        this.duration = duration;
        this.annualCosts = annualCosts;
        this.reduction = reduction;
        this.consumption = consumption;
        this.cooler = cooler;
        this.capacity = capacity;
        this.forestationArea = forestationArea;
    }


    /**
     * POST: Die Methode gibt eine positive Zahl (weder NaN noch Infinity) zurück,
     *       die die direkt aufgeforstete Fläche in Hektar angibt.
     */
    public double forestationArea() {
        return this.forestationArea;
    }

    /**
     * POST: Die Methode gibt eine positive Zahl zurück,
     *       die die gesicherte oder zusätzlich verfügbare Trinkwassermenge in Kubikmetern angibt.
     */
    @Override
    public int capacity() {
        return this.capacity;
    }

    /**
     * POST: Die Methode gibt eine positive Zahl (weder NaN noch Infinity) zurück,
     *       die das Gewicht des langfristig gebundenen CO2 in Tonnen angibt.
     */
    @Override
    public double reduction() {
        return this.reduction;
    }

    /**
     * POST: Die Methode gibt eine positive Zahl (weder NaN noch Infinity) zurück,
     * die die durchschnittlich pro Tag verdunstete Wassermenge in Litern angibt.
     */
    @Override
    public double consumption() {
        return this.consumption;
    }

    /**
     * POST: Die Methode gibt eine positive Zahl (weder NaN noch Infinity) zurück,
     *       die angibt, um wie viel Grad Celsius die Temperatur im betroffenen Bereich
     *       durchschnittlich gesenkt wird.
     */
    @Override
    public double cooler() {
        return this.cooler;
    }

    /**
     * POST: Die Methode gibt immer den Wert 0.0 zurück, da es sich um eine Maßnahme mit
     *       Verdunstungskühlung handelt.
     */
    @Override
    public double warmer() {
        return 0.0;
    }

    /**
     * POST: Die Methode gibt eine ganze Zahl zurück, die mindestens 1 beträgt und die voraussichtliche
     *       Wirkungsdauer in Jahren angibt.
     */
    @Override
    public int duration() {
        return this.duration;
    }

    /**
     * POST: Die Methode gibt eine positive Zahl (weder NaN noch Infinity) zurück,
     *       die die geschätzten jährlichen Kosten für die Folgejahre angibt.
     */
    @Override
    public double annualCosts() {
        return this.annualCosts;
    }

    /**
     * POST: Die Methode gibt eine nicht leere Zeichenkette zurück, die weder null noch leer ist
     *       und das zusammenhängende Waldgebiet beschreibt.
     */
    @Override
    public String area() {
        return this.area;
    }

    /**
     * POST: Die Methode gibt eine nicht leere Zeichenkette zurück, die weder null noch leer ist
     *       und die Voraussetzungen der Maßnahme beschreibt.
     */
    @Override
    public String precondition() {
        return this.precondition;
    }

    /**
     * POST: Die Methode gibt eine nicht leere Zeichenkette zurück, die weder null noch leer ist
     *       und die erwarteten Auswirkungen beschreibt.
     */
    @Override
    public String expectations() {
        return this.expectations;
    }

    /**
     * POST: Die Methode gibt eine nicht negative Zahl (weder NaN noch Infinity) zurück,
     *       die die Kosten im Jahr der Durchführung angibt.
     */
    @Override
    public double costs() {
        return this.costs;
    }
}
