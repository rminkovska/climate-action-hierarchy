//Eine Maßnahme, die die Verdunstung von Wasser zur Kühlung nutzt
public interface EvaporativeCooling extends Cooling {
    //Nachbedingung: die Methode gibt eine positive Zahl zurück, die nicht NaN/Infinity ist
    //Diese Methode gibt die Menge an Wasser in Liter zurück, die durchschnittlich pro Tag durch die Maßnahme verdunstet wird
    double consumption();

    //Nachbedingung: die Methode gibt immer 0.0 zurück
    @Override
    double warmer();
}
