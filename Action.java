//Invariante: Wenn für zwei beliebige Actions a und b gilt a.next() == b und b!=null, dann gilt auch
//b.previous() == a
public interface Action {
    //Nachbedingung: Die Methode muss nicht leeres String oder null zurückgeben.
    //Die Voraussetzungen für die Maßnahme
    String precondition();
    //Nachbedingung: Die Methode muss nicht leeres String oder null zurückgeben.
    //Wirkungsweise und Auswirkungen
    String expectations();

    //Nachbedingung: Die Methode muss nicht ein negatives Wert zurückgeben.
    double costs();

    default Action previous() {
        Node n = Node.of(this).previous();

        if (n == null) {
            return null;
        }

        return n.owner();
    }
    default Action next() {
        Node n = Node.of(this).next();

        if (n == null) {
            return null;
        }

        return n.owner();
    }

    //Vorbedingungen: Action a muss nicht =null sein, muss nicht =this sein und muss noch nicht ein Teil
    //der verketteten Liste sein
    default void add(Action a) {
        Node.of(this).add(Node.of(a));
    }
    default void addBefore(Action a) {
        Node.of(this).addBefore(Node.of(a));
    }

    //Nachbedingung: Die vorige und folgende Actions (z.B. b und c) sollen jetzt b.next==c und c.previous==b erfüllen

    default void remove() {
        Node.of(this).remove();
    }
}
