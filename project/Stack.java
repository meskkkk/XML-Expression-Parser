package project;

public class Stack extends SLL {

    private int t;

    Stack() {
        t = -1;
    }

    public boolean isEmpty() {
        return t == -1;
    }

    public int size() {
        return t + 1;
    }

    //adding element to the top of stack
    public void push(Object x) {
        addToHead(x);
        t++;
    }

    //deleting last element from stack
    public Object pop() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return -1;
        } else {
            t--;
            return deleteFromHead();
        }
    }

    //showing last element in stack
    public Object top() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return -1;
        } else {
            Object x = deleteFromHead();
            addToHead(x);
            return x;
        }
    }
}
