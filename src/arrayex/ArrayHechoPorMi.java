package arrayex;

public class ArrayHechoPorMi<T> {
    private Node<T> primerNode;
    private Node<T> ultimNode;
    private int nombreElements;

    public ArrayHechoPorMi() {
        ultimNode = null;
        primerNode = null;
        nombreElements = 0;
    }

    public void add(T e) {
        Node<T> nouNode = new Node<>(e, null, null);
        if (isEmpty()) {
            primerNode = nouNode;
            ultimNode = nouNode;
        } else {
            nouNode.setAnteriorNode(ultimNode);
            ultimNode.setSeguentNode(nouNode);
            ultimNode = nouNode;
        }
        nombreElements++;
    }

    public T get(int index) {
        Node<T> nodeSeleccionat = primerNode;
        for (int i = 1; i <= index; i++) {
            nodeSeleccionat = nodeSeleccionat.getSeguentNode();
        }
        return nodeSeleccionat.getContingut();
    }

    private Node<T> getNode(int index) {
        Node<T> nodeSeleccionat = primerNode;
        for (int i = 0; i < index; i++) {
            nodeSeleccionat = nodeSeleccionat.getSeguentNode();
        }
        return nodeSeleccionat;
    }

    public int size() {
        return nombreElements;
    }

    public String toString() {
        String res = "";
        Node<T> actual = primerNode;
        for (int i = 0; i < nombreElements; i++) {
            res += actual.getContingut().toString() + " ";
            actual = actual.getSeguentNode();
        }
        return res;
    }

    public void remove(int Index) {
        Node<T> nodeSeleccionat = this.getNode(Index);
        if (nodeSeleccionat.getAnteriorNode() == null) {
            primerNode = nodeSeleccionat;
            Node<T> nodeSeguent = nodeSeleccionat.getSeguentNode();
            nodeSeleccionat.setSeguentNode(null);
            nodeSeguent.setAnteriorNode(null);
        } else if (nodeSeleccionat.getSeguentNode() == null) {
            ultimNode = nodeSeleccionat;
            Node<T> nodeAnterior = nodeSeleccionat.getAnteriorNode();
            nodeSeleccionat.setAnteriorNode(null);
            nodeAnterior.setSeguentNode(null);
        } else {
            Node<T> nodeAnterior = nodeSeleccionat.getAnteriorNode();
            Node<T> nodeSeguent = nodeSeleccionat.getSeguentNode();
            nodeAnterior.setSeguentNode(nodeSeleccionat.getSeguentNode());
            nodeSeguent.setAnteriorNode(nodeSeleccionat.getAnteriorNode());
            nodeSeleccionat.setAnteriorNode(null);
            nodeSeleccionat.setSeguentNode(null);
        }
        nombreElements--;
    }

    private boolean isEmpty() {
        return primerNode == null;
    }
}