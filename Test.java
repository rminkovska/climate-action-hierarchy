/*

AUFGABEVERTEILUNG UND ZUSSAMENARBEIT

Gemeinsame Arbeiten:
- Gemeinsame Analyse der Spezifikation sowie Erarbeitung und Abstimmung der Untertypbeziehungen und Zusicherungen (Invarianten, Vor- und Nachbedingungen).
- Gegenseitiges Code-Review zur Sicherstellung der Ersetzbarkeit (Liskov-Prinzip) und Konsistenz der Typ-Hierarchie.
- Jeder hat die Zusicherungen und Kommentare für seine eigenen Typen selbst verfasst.

Individuelle Zuständigkeiten:
1. Alex, Implementierung der Basishierarchie und der zeitlichen/allgemeinen Typen:
- Action (inklusive der Hilfsklasse Node für die doppelt verkettete Liste)
- LocalAction
- PermanentAction
- ImmediateAction
- PlantBased
- CO2Binding.

2. Rada, Implementierung der Maßnahmen:
- Cooling
- EvaporativeCooling
- Shadowing
- GreenUmbrella
- UrbanLandscaping.

3. Borbala
- Ausarbeitung des ersten Grobkonzepts zur Strukturierung der Aufgabe.
- Implementierung von WaterSupply und Forestation.
- Erstellung der Testklasse (Test.java) inklusive Hilfsklassen zum Testen der Ersetzbarkeit, Begründung der nicht bestehenden
    Untertypbeziehungen sowie abschließende Integration und Gesamttest des Projekts.

KI-NÜTZUNG

KI-EINSATZ:
- Alex: Nutzung von ChatGPT zur Übersetzung der Aufgabe in die Muttersprache + grammatische Korrektur
- Rada: Nutzung von ChatGPT zur Übersetzung der Aufgabe in die Muttersprache + grammatische Korrektur
- Borbala: Nutzung von Gemini für realistische Zahlenwerte in Test.java + Übersetzung der Aufgabe in die Muttersprache + grammatische Korrektur

BEGRÜNDUNG DER NICHT BESTEHENDEN UNTERTYPBEZIEHUNGEN ist unten
*/

public class Test{

    // --- HAUPTMETHODE ---

    public static void main(String[] args) {
        // Konkrete System-Objekte erzeugen
        GreenUmbrella umbrella = new GreenUmbrella(
                "Square", "free space", "temporary shade and cooling",
                450.0, 12.5, 1.8
        );

        UrbanLandscaping park = new UrbanLandscaping(
                "park", "unsealing of the ground", "long-term shade and cooling",
                85000.0, 25, 4200.0,
                350.0, 3.2, 0.25
        );

        Forestation forest = new Forestation(
                "forest region", "avaiable space", "long-term CO2 binding and rainwater retention ",
                150000.0, 80, 3500.0,
                1250.5, 5000.0, 2.5,
                45000, 120.0
        );

        // Hilfsobjekte für Zwischen-Interfaces erzeugen
        AirConditioner ac = new AirConditioner("apartment 2", 5.0, 1.5);
        SunShade sunshade = new SunShade("terasse", 0.15, 2.8, 0.7);
        EmergencyWaterTank tank = new EmergencyWaterTank("city", 10000);
        FlowerInVase flowers = new FlowerInVase();

        System.out.println("=== TEST 1: DOPPELT VERKETTETEN LISTE (Action) ===");
        testLinkedList(umbrella, park, forest, tank);

        System.out.println("\n=== TEST 2: ERSETZBARKEIT FÜR COOLING UND EVAPORATIVE COOLING ===");
        // Alle Untertypen von Cooling müssen cooler() > 0 und warmer() >= 0 erfüllen
        testCooling(umbrella);
        testCooling(park);
        testCooling(forest);
        testCooling(ac);
        testCooling(sunshade);

        // Untertypen von EvaporativeCooling müssen zusätzlich warmer() == 0.0 und consumption() > 0 erfüllen
        testEvaporativeCooling(umbrella);
        testEvaporativeCooling(park);
        testEvaporativeCooling(forest);

        System.out.println("\n=== TEST 3: ERSETZBARKEIT FÜR SHADOWING ===");
        testShadowing(park);
        testShadowing(sunshade);

        System.out.println("\n=== TEST 4: ERSETZBARKEIT FÜR PERMANENT UND IMMEDIATE ACTION ===");
        testPermanentAction(park);
        testPermanentAction(forest);
        testPermanentAction(sunshade);

        testImmediateAction(umbrella);
        testImmediateAction(tank);
        testImmediateAction(flowers);

        System.out.println("\n=== TEST 5: ERSETZBARKEIT FÜR WATERSUPPLY, CO2BINDING, PLANTBASED ===");
        testWaterSupply(forest);
        testWaterSupply(tank);
        testCO2Binding(forest);
        testPlantBased(umbrella);
        testPlantBased(park);
        testPlantBased(forest);
        testPlantBased(flowers);
    }

    // --- TEST METHODE ---

    /* NOTE: Kurze Erklärung

    Die Testmethoden erwarten immer einen Obertyp als Parameter und prüfen, ob die Rückgabewerte die Zusicherungen (Nachbedingungen und Invarianten) einhalten
    In der main-Methode übergeben wir dann alle passenden Untertypen an diese Methoden, um zu zeigen, dass die Untertypbeziehungen gültig sind
    Was bedeutet jeder Untertyp kann an Stelle seines Obertyps verwendet werden

     */

    private static void testLinkedList(Action a1, Action a2, Action a3, Action a4) {
        a1.add(a2); // List: a1 <-> a2
        a2.add(a4); // List: a1 <-> a2 <-> a4
        a4.addBefore(a3);// List: a1 <-> a2 <-> a3 <-> a4

        boolean forwardOk = (a1.next() == a2) && (a2.next() == a3) && (a3.next() == a4) && (a4.next() == null);
        boolean backwardOk = (a4.previous() == a3) && (a3.previous() == a2) && (a2.previous() == a1) && (a1.previous() == null);
        System.out.println("Verkettung vorwärts/rückwärts konsistent: " + (forwardOk && backwardOk));

        // Element aus der Mitte entfernen (a2)
        a2.remove();
        boolean afterRemoveOk = (a1.next() == a3) && (a3.previous() == a1) && (a2.next() == null) && (a2.previous() == null);
        System.out.println("Nach remove(a2) konsistent: " + afterRemoveOk);
    }

    private static void testCooling(Cooling c) {
        // Alle Untertypen von Cooling müssen cooler() > 0 und warmer() >= 0 erfüllen
        boolean valid = c.cooler() > 0.0 && !Double.isNaN(c.cooler()) && !Double.isInfinite(c.cooler())
                && c.warmer() >= 0.0 && !Double.isNaN(c.warmer()) && !Double.isInfinite(c.warmer())
                && c.area() != null && !c.area().isEmpty();
        System.out.println("Cooling [" + c.area() + "]: cooler=" + c.cooler()  + ", warmer=" + c.warmer() + " -> valid=" + valid);
    }

    private static void testEvaporativeCooling(EvaporativeCooling ec) {
        // Untertypen von EvaporativeCooling müssen zusätzlich warmer() == 0.0 und consumption() > 0 erfüllen
        boolean valid = (ec.warmer() == 0.0) && (ec.consumption() > 0.0);
        System.out.println("EvaporativeCooling [" + ec.area() + "]: consumption=" + ec.consumption() + ", warmer=" + ec.warmer() + " -> valid=" + valid);
    }

    private static void testShadowing(Shadowing s) {
        double t = s.transparency();
        boolean valid = (t > 0.0 && t <= 1.0) && (s.duration() >= 1);
        System.out.println("Shadowing [" + s.area() + "]: transparency=" + t + ", warmer=" + s.warmer() + " -> valid=" + valid);
    }

    private static void testPermanentAction(PermanentAction pa) {
        boolean valid = (pa.duration() >= 1) && (pa.annualCosts() > 0.0) && (pa.costs() >= 0.0);
        System.out.println("PermanentAction: duration=" + pa.duration() + ", annualCosts=" + pa.annualCosts() + " -> valid=" + valid);
    }

    private static void testImmediateAction(ImmediateAction ia) {
        boolean valid = (ia.costs() >= 0.0) && (ia.precondition() != null) && !ia.precondition().isEmpty();
        System.out.println("ImmediateAction: costs=" + ia.costs() + ", expectations=" + ia.expectations() + " -> valid=" + valid);
    }

    private static void testWaterSupply(WaterSupply ws) {
        boolean valid = (ws.capacity() > 0) && (ws.area() != null) && !ws.area().isEmpty();
        System.out.println("WaterSupply [" + ws.area() + "]: capacity=" + ws.capacity() + " m3 -> valid=" + valid);
    }

    private static void testCO2Binding(CO2Binding cb) {
        boolean valid = (cb.reduction() > 0.0) && (cb.duration() >= 1);
        System.out.println("CO2Binding: reduction=" + cb.reduction() + " t, duration=" + cb.duration() + " -> valid=" + valid);
    }

    private static void testPlantBased(PlantBased pb) {
        boolean valid = (pb.expectations() != null) && !pb.expectations().isEmpty();
        System.out.println("PlantBased: expectations='" + pb.expectations() + "' -> valid=" + valid);
    }
}

// --- HILFSKLASSEN NUR ZUM TESTEN (NICHT ZUM EIGENTLICHEN SYSTEM GEHÖREND) ---

// Nicht zum eigentlichen System gehörend: Technische Kühlung (kein EvaporativeCooling, da warmer() > 0 möglich)
class AirConditioner implements Cooling {
    private final String area;
    private final double cooler;
    private final double warmer;

    AirConditioner(String area, double cooler, double warmer) {
        this.area = area;
        this.cooler = cooler;
        this.warmer = warmer;
    }

    @Override public String area() { return area; }
    @Override public double cooler() { return cooler; }
    @Override public double warmer() { return warmer; }
    @Override public String precondition() { return "AC can be installed"; }
    @Override public String expectations() { return "Cools indoor area, warms outdoor area"; }
    @Override public double costs() { return 1200.0; }
}

// Nicht zum eigentlichen System gehörend: Technische Beschattung (nicht PlantBased, warmer() >= 0 erlaubt)
class SunShade implements Shadowing {
    private final String area;
    private final double transparency;
    private final double cooler;
    private final double warmer;

    SunShade(String area, double transparency, double cooler, double warmer) {
        this.area = area;
        this.transparency = transparency;
        this.cooler = cooler;
        this.warmer = warmer;
    }

    @Override public String area() { return area; }
    @Override public double transparency() { return transparency; }
    @Override public double cooler() { return cooler; }
    @Override public double warmer() { return warmer; }
    @Override public int duration() { return 15; }
    @Override public double annualCosts() { return 50.0; }
    @Override public String precondition() { return "enough place at area"; }
    @Override public String expectations() { return "permanent shading of area"; }
    @Override public double costs() { return 3000.0; }
}

// Nicht zum eigentlichen System gehörend: Kurzfristige Trinkwasser-Sofortmaßnahme
class EmergencyWaterTank implements WaterSupply, ImmediateAction {
    private final String area;
    private final int capacity;

    EmergencyWaterTank(String area, int capacity) {
        this.area = area;
        this.capacity = capacity;
    }

    @Override public String area() { return area; }
    @Override public int capacity() { return capacity; }
    @Override public String precondition() { return "clear access for tanker truck"; }
    @Override public String expectations() { return " enough drinking water supply for a few days"; }
    @Override public double costs() { return 800.0; }
}

// Nicht zum eigentlichen System gehörend: Kurzlebige Pflanzenmaßnahme ohne messbare Kühlung
class FlowerInVase implements PlantBased, ImmediateAction {
    @Override public String precondition() { return "enough water in vase"; }
    @Override public String expectations() { return "temporary indoor greenery"; }
    @Override public double costs() { return 25.0; }
}

/*
BEGRÜNDUNG DER NICHT BESTEHENDEN UNTERTYPBEZIEHUNGEN

ImmediateAction — PermanentAction
- Damit eine Action eine ImmediateAction sein kann, muss sie eine duration < 1 Jahr besitzen.
- Damit eine Action eine PermanentAction sein kann, muss sie eine duration >= 1 Jahr besitzen.
- ImmediateAction und PermanentAction (sowie ihre jeweiligen Untertypen) sind zueinander komplementär und schließen sich gegenseitig aus.

WaterSupply — ImmediateAction
- (Richtung -->) Laut Beschreibung WaterSupply kann ImmediateAction, aber auch PermanentAction sein ==> WaterSupply nicht auf ImmediateAction eingeschränkt.
- (Richtung <--) ImmediateAction muss nicht die Trinkwasserversorgung eines begrenzten Gebiets verbessern oder sicherstellen. ==> ImmideateAction ist kein Untertyp von WaterSupply

WaterSupply — PermanentAction
- (Richtung -->) Laut Beschreibung WaterSupply kann ImmediateAction, aber auch PermanentAction sein ==> WaterSupply nicht auf PermanentAction eingeschränkt.
- (Richtung <--) PermanentAction muss nicht die Trinkwasserversorgung eines begrenzten Gebiets verbessern oder sicherstellen. ==> PernamentAction ist kein Untertyp von WaterSupply

CO2Binding — LocalAction (sowie Cooling, EvaporativeCooling, Shadowing, WaterSupply)
- (Richtung -->) Eine Action ist LocalAction, wenn sie beschränkt ist (= auf einen bestimmbaren lokalen Bereich auswirkt und nicht auf die gesamte Erde)
- Bei CO2Binding wird Kohlenstoff aus der freien Luft gebunden, und laut Beschreibung gibt es weltweit nur eine Art von Luft (gibt es nur ein Atmosphäre).
- Globale Auswirkungen und lokal begrenzte Auswirkungen einander ausschließen ==> CO2Binding kann kein Untertyp von LocalAction sein (und deshalb auch nicht von Cooling, EvaporativeCooling, Shadowing oder WaterSupply)
- (Richtung <--) LocalAction muss nicht das CO2 für mindenstens 10 Jahren binden.

CO2Binding — UrbanLandscaping
- (Rivhtung --> ) CO2Binding Action muss nicht dauerhaften Grünraum im städtischen Bereich schaffen ==> CO2Binding ist kein Untertyp von UrbanLandscaping
- (Richtung <--) Laut Aufgabe kann bei UrbanLandscaping nicht von einer langfristigen Bindung von CO2 ausgegangen werden ==> UrbanLandscaping ist kein Untertyp von CO2Binding

CO2Binding — GreenUmbrella
- (Richtung -->) CO2Binding-Maßnahme ist kein transportabler Sonnenschirm mit Pflanzen ==> CO2Binding ist kein Untertyp von GreenUmbrella
- (Richtung <--) Laut Aufgabe kann beim GreenUmbrella nicht von einer CO2-Bindung ausgegangen werden
                 + GreenUmbrella istkurzfristig, während CO2Binding mindestens zehn Jahre wirkt ==> GreenUmbrella ist kein Untertyp von CO2Binding

CO2Binding — PlantBased
- (Richtung -->) CO2Binding muss nicht durch Pflanzen umgesetzt werden ==> CO2Binding ist kein Untertyp von PlantBased.
- (Richtung <--) PlantBased umfasst auch kurzlebige Pflanzen, die kein CO2 für mindestens zehn Jahre binden ==> PlantBased ist kein Untertyp von CO2Binding.

GreenUmbrella — PermanentAction
- (Richtung -->) GreenUmbrella kann nicht laut Aufgabe als PermanentAction betrachtet werden ==> GreenUmbrella ist kein Untertyp von PermanentAction
- (Richtung <--) PermanentAction muss nicht ein transportabler grüner Schirm.==> PermanentAction ist kein Untertyp von GreenUmbrella


GreenUmbrella — Shadowing
- Laut Aufgabe für Shadowing Beschreibung „Kurzfristige und provisorische Maßnahmen, etwa vorübergehend aufgestellte Sonnenschirme oder Zelte, werden nicht als eine Form von Shadowing betrachtet.“
- Weil GreenUmbrella nur als kurzfristige Maßnahme betrachtet werden kann und Shadowing auf eine langfristige Wirkung ausgelegt ist, gibt es keine Untertypbeziehung zwischen ihnen.


Forestation — Shadowing
- (Richtung -->) Laut Aufgabe für Forestation Beschreibung "Aufforstung zur Beschattung menschlicher Aufenthaltsräume unbrauchbar, weil sich entsprechende Waldflächen durch viel Unterholz kaum für den menschlichen Aufenthalt eignen"
                 Shadowing: Betrifft gezielt die Beschattung eines menschlichen Aufenthaltsraums. ==> Forestation ist kein Untertyp von Shadowing
- (Richting <--) Shadowing muss nicht ein Aufforstung garantieren ==> Shadowing ist kein Untertyp von Forestation

PlantBased — EvaporativeCooling (sowie Cooling, Shadowing, LocalAction, ImmediateAction, PermanentAction)
- (Richtung -->) Laut Aufgabe verdunsten alle Pflanzen Wasser über ihre Oberfläche
                 aber die Pflanzen müssen nicht darauf abzielen, die Temperatur eines Raumes messbar abzusenken (Cooling / EvaporativeCooling). ==> PlantBased ist kein Untertyp von EvaporativeCooling (sowie Cooling, Shadowing, LocalAction, ImmediateAction, PermanentAction)
- (Richtung <--) EvaporativeCooling (sowie Cooling, Shadowing, LocalAction, ImmediateAction, PermanentAction) kann auch durch Technologie passieren (muss es nicht unbedingt Pflanzen sein) ==> EvaporativeCooling ist kein Untertyp PlantBased

LocalAction (sowie Cooling, EvaporativeCooling) — ImmediateAction / PermanentAction
- (Richtung -->) Laut Beschreibung LocalAction kann ImmediateAction, aber auch PermanentAction sein ==> LocalAction nicht auf ImmediateAction/PermanentAction eingeschränkt
- (Richtung <--) ImmediateAction/PermanentAction muss nicht auf einen lokalen Bereich begrenzt sein. ==> ImmideateAction/PermanentAction ist kein Untertyp von LocalAction

WaterSupply — Cooling, EvaporativeCooling, Shadowing, PlantBased
- (Richtung -->) Das Verbessern oder Sicherstellen der Trinkwasserversorgung senkt nicht zwingend die Lufttemperatur (Cooling)
                                                                             nutzt nicht zwingend Wasserverdunstung zur Kühlung (EvaporativeCooling)
                                                                             beschattet keine Aufenthaltsräume (Shadowing)
                                                                             benötigt nicht zwingend Pflanzen (PlantBased)
                                                                             ==> WaterSupply ist kein Untertyp von Cooling, EvaporativeCooling, Shadowing, PlantBased
- (Richtung <--) Cooling, EvaporativeCooling, Shadowing, PlantBased Actions verbessern nicht automatisch die Trinkwasserversorgung
                ==> Cooling, EvaporativeCooling, Shadowing, PlantBased ist kein Untertyp von WaterSupply

Forestation — UrbanLandscaping
- Forestation schafft große, zusammenhängende Waldflächen, die für den menschlichen Aufenthalt ungeeignet sind, und bindet langfristig CO2
- UrbanLandscaping schafft städtischen Grünraum zur Beschattung menschlicher Aufenthaltsräume und bindet wegen der intensiven Pflege kein CO2
= Daher ist keiner der beiden Typen ein Untertyp des anderen

Shadowing — EvaporativeCooling
- (Richtung -->) Shadowing kann auch durch technische Einrichtungen ohne Wasserverdunstung erfolgen ==> Shadowing ist kein Untertyp von EvaporativeCooling
- (Richtung <--) EvaporativeCooling muss nicht einen menschlichen Aufenthaltsraum beschatten ==> EvaporativeCooling ist kein Untertyp von Shadowing

 */