package project;

public class SLL {

    private node head;
    private node tail;

    public SLL() {
        head = tail = null;
    }

    public void addToHead(Object v) {
        if (head == null && tail == null) {
            node NewNode = new node(v);
            head = tail = NewNode;
        } else {
            node NewNode = new node(v, head);
            head = NewNode;
        }
    }

    public void addToTail(Object v) {
        if (head == null && tail == null) {
            head = tail = new node(v);
        } else {
            //tail=new Node(v,null);
            tail.next = new node(v);
            tail = tail.next;
        }
    }

    public Object deleteFromHead() {
        if (head == null && tail == null) {
            return 0;
        } else {
            Object value = head.value;
            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
            }
            return value;

        }
    }

    public Object deleteFromTail() {
        if (head == null && tail == null) {
            return 0;
        } else {
            Object value = tail.value;
            if (head == tail) {
                head = tail = null;
            } else {
                node i;
                for (i = head; i.next != tail; i = i.next);
                tail = i;
                tail.next = null;
            }
            return value;
        }
    }

    public void deleteNode(Object value) {
        if (head == null && tail == null) { //no node exists
            System.out.println("list is empty");
        } else {
            if (head == tail) //one node only exists
            {
                head = tail = null;
            } else if (head.value == value) //the node to delete is head
            {
                head = head.next;
            } else {
                node i, j;
                for (i = head, j = head.next; (j != null) && !(j.value == value); i = i.next, j = j.next);
                if (j != null) {
                    i.next = j.next;
                } else if (j == tail) {
                    tail = i;
                }
            }
        }
    }

    public boolean isInList(Object value) {
        node i;
        for (i = head; (i != null) && !(i.value == value); i = i.next);
        return (i != null);
    }

    public void printList() {
        node i = head;
        System.out.println("the singly linked list is:");
        while (i != null) {
            System.out.print(i.value + " ");
            i = i.next;
        }
    }

    public void addNode(Object value, int position) {
        node i = head;
        for (int j = 0; (j <= position - 1) && (i.next != null); j++) {
            i = i.next;
        }
        node newNode = new node(value);
        newNode.next = i.next;
        i.next = newNode;
    }
}
