package tp2.linkedlist;
public class SinglyListClass {
    private static class Node {
        Integer element;
        Node next;
        Node(Integer e, Node n) { element = e; next = n; }
    }

    private Node head = null;
    private int size = 0;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public Integer first() { return isEmpty() ? null : head.element; }

    public Integer last() {
        if (isEmpty()) return null;
        Node c = head;
        while (c.next != null) c = c.next;
        return c.element;
    }

    public void addFirst(Integer e) { head = new Node(e, head); size++; }

    public void addLast(Integer e) {
        Node n = new Node(e, null);
        if (isEmpty()) head = n;
        else { Node c = head; while (c.next != null) c = c.next; c.next = n; }
        size++;
    }

    public Integer removeFirst() {
        if (isEmpty()) return null;
        Integer v = head.element; head = head.next; size--; return v;
    }
    
     Node beforeLast(Node head) {
        if (head == null || head.next == null) return null;
        Node c = head;
        while (c.next.next != null) c = c.next;
        return c;
    }

    void reverse() {
        Node prev = null, curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    void swapNodes(Node x, Node y) {
    if (x == null || y == null || x == y || head == null) return;
    Node pX = null, cX = head;
    while (cX != null && cX != x) { pX = cX; cX = cX.next; }
    Node pY = null, cY = head;
    while (cY != null && cY != y) { pY = cY; cY = cY.next; }
    if (cX == null || cY == null) return;

    if (cX.next == cY) {
        if (pX != null) pX.next = cY; else head = cY;
        cX.next = cY.next;
        cY.next = cX;
        return;
    }
    if (cY.next == cX) {
        swapNodes(y, x);
        return;
    }
    if (pX != null) pX.next = cY; else head = cY;
    if (pY != null) pY.next = cX; else head = cX;
    Node tmp = cX.next; cX.next = cY.next; cY.next = tmp;
}
}


