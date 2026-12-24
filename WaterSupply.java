/*
Invariante (semantisch):

- Maßnahme zur Verbesserung oder Sicherstellung der Trinkwasserversorgung eines begrenzten Gebiets ==> Untertyp von LocalAction
- Die Wirkungsdauer ist nicht festgelegt (kann sowohl Sofortmaßnahme als auch dauerhafte Maßnahme sein) ==> kein Untertyp von ImmediateAction oder PermanentAction

Invariante (Wertebereiche):
- capacity > 0

 */
public interface WaterSupply extends LocalAction {

    /**
     * POST: Die Methode gibt eine positive ganze Zahl (> 0) zurück, die beschreibt,
     *       wie viele Kubikmeter an Trinkwasser durch diese Maßnahme
     *       gesichert oder zusätzlich verfügbar werden.
     */
    int capacity();

}