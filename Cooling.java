//Invariante: Die Maßnahme zielt ab, die Temperatur im betroffenen Bereich abzusenken
//Invariante: Die Temperatur im Nahbereich der betroffenen Bereich (außer betroffenen Bereich) steigt oder bleibt die gleiche
public interface Cooling extends LocalAction {
    //Nachbedingung: die Methode gibt eine positive Zahl zurück, die nicht NaN/Infinity ist
    //Diese Methode gibt zurück um wie viel Grad Celsius die Temperatur im betroffenen Bereich durchschnittlich abgesenkt wird
    double cooler();

    //Nachbedingung: die Methode gibt eine nicht- negative Zahl zurück, die nicht NaN/Infinity ist
    //Diese Methode gibt zurück um wie viel Grad Celsius die Temperatur im Nahbereich maximal steigt
    double warmer();
}
