package project;

public class node {

    Object value;
    node next;

    public node() {
        value = 0;
        next = null;
    }

    public node(Object v) {
        value = v;
        next = null;
    }

    public node(Object v, node newNode) {
        value = v;
        next = newNode;
    }
}
