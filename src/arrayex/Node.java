package arrayex;

public class Node<T> {
    private T contingut;
    private Node<T> seguentNode;
    private Node<T> anteriorNode;

    public Node(T contingut, Node<T> anteriorNode, Node<T> seguentNode) {
        this.contingut = contingut;
        this.seguentNode = seguentNode;
        this.anteriorNode = anteriorNode;
    }

    public T getContingut() {
        return contingut;
    }

    public void setContingut(T contingut) {
        this.contingut = contingut;
    }

    public Node<T> getSeguentNode() {
        return seguentNode;
    }

    public void setSeguentNode(Node<T> seguentNode) {
        this.seguentNode = seguentNode;
    }

    public Node<T> getAnteriorNode() {
        return anteriorNode;
    }

    public void setAnteriorNode(Node<T> anteriorNode) {
        this.anteriorNode = anteriorNode;
    }
}