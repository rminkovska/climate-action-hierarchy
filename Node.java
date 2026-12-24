import java.util.IdentityHashMap;

class Node {

    private static final IdentityHashMap<Action, Node> nodes =
            new IdentityHashMap<>();

    private final Action owner;
    private Node previous = null;
    private Node next = null;

    private Node(Action owner) {
        this.owner = owner;
    }

    static Node of(Action a) {
        return nodes.computeIfAbsent(a, Node::new);
    }

    Action owner() {
        return owner;
    }

    Node previous() {
        return previous;
    }

    Node next() {
        return next;
    }

    void add(Node n) {
        n.previous = this;
        n.next = this.next;

        if (this.next != null) {
            this.next.previous = n;
        }

        this.next = n;
    }

    void addBefore(Node n) {
        n.next = this;
        n.previous = this.previous;

        if (this.previous != null) {
            this.previous.next = n;
        }

        this.previous = n;
    }

    void remove() {
        if (this.previous != null) {
            this.previous.next = this.next;
        }

        if (this.next != null) {
            this.next.previous = this.previous;
        }

        this.previous = null;
        this.next = null;
    }
}