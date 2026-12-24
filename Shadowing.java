//Invariante: Die Beschattung betrifft einen menschlichen Aufenthaltsraum und ist auf eine langfristige Wirkung ausgelegt
//Eine Maßnahme, die die Temperatur des beschatteten Raums durch Eliminierung oder Minderung direkter Sonneneinstrahlung senkt
public interface Shadowing extends Cooling, PermanentAction{

    //Diese Methode gibt eine Zahl zurück, die besagt, um welchen Anteil die direkte Sonneneinstrahlung durch die Maßnahme gemindert wird
    //Nachbedingung: die Methode gibt eine Zahl zurück, die größer 0 und kleiner oder gleich 1 ist
    double transparency();

    //Nachbedingung: die Methode gibt  >= 0.0 zurück
    @Override
    double warmer();
}
