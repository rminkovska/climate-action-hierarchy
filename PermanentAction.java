//Invariante: Die Maßnahme zielt auf eine dauerhafte Veränderung ab.
public interface PermanentAction extends Action {
    //Nachbedingung: Gibt mindtens 1 zurück.
    int duration(); //an Jahren

    //Nachbedingung: Gibt > 0 zurück.
    //Kosten beziehen sich auf die Folgejahre, nicht auf das erste Jahr.
    double annualCosts(); //jährliche Kosten
}
