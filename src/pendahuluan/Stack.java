package pendahuluan;

public class Stack {
    private Link top;

    private class Link {
        public Object data;
        public Link next;

        public Link(Object data) {
            this.data = data;
        }
    }

    public Stack() {
        top = null;
    }

    public void push(Object item) {
        Link newLink = new Link(item);
        newLink.next = top;
        top = newLink;
    }

    public Object pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }
        Object tempData = top.data;
        top = top.next;
        return tempData;
    }

    public boolean isEmpty() {
        return (top == null);
    }
}