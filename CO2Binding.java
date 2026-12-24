//Invariante: Der gebundene Kohlenstoff kann während dieser Zeit nicht als Bestandteil von CO₂
// in der freien Luft vorkommen.
//Invariante:CO2 wird für mindestens zehn Jahre gebunden.
public interface CO2Binding extends PermanentAction{

    //Nachbedingung: Die Rückgabe muss positiv sein.
    double reduction(); //die Menge des durch die Maßnahme langfristig gebundenen CO2 in Tonnen
}
