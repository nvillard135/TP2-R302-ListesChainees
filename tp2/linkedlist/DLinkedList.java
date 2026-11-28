package tp2.linkedlist;
public class DLinkedList {
    private static class DNode {
        Integer element;
        DNode prev, next;
        DNode(Integer e, DNode p, DNode n) { element = e; prev = p; next = n; }
    }

    private DNode header, trailer;
    private int size = 0;

    public DLinkedList() {
        header = new DNode(null, null, null);
        trailer = new DNode(null, header, null);
        header.next = trailer;
        size = 0;
    }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public Integer first() { return isEmpty() ? null : header.next.element; }
    public Integer last() { return isEmpty() ? null : trailer.prev.element; }
    public void addFirst(Integer e) { addBetween(e, header, header.next); }
    public void addLast(Integer e) { addBetween(e, trailer.prev, trailer); }
    public Integer removeFirst() { return isEmpty() ? null : remove(header.next); }
    public Integer removeLast() { return isEmpty() ? null : remove(trailer.prev); }
    
    private void addBetween(Integer e, DNode pred, DNode succ) {
        DNode n = new DNode(e, pred, succ);
        pred.next = n; succ.prev = n; size++;
    }
    private Integer remove(DNode n) {
        n.prev.next = n.next; n.next.prev = n.prev; size--;
        return n.element;
    }
    public static DLinkedList concat(DLinkedList L, DLinkedList M) {
        DLinkedList res = new DLinkedList();
        for (DNode c = L.header.next; c != L.trailer; c = c.next) res.addLast(c.element);
        for (DNode c = M.header.next; c != M.trailer; c = c.next) res.addLast(c.element);
        return res;
    }
    int countCircular(DNode start) {
        if (start == null) return 0;
        int k = 1;
        for (DNode c = start.next; c != start; c = c.next) k++;
        return k;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DLinkedList)) return false;
        DLinkedList other = (DLinkedList) o;
        if (this.size != other.size) return false;
        DNode a = this.header.next, b = other.header.next;
        while (a != this.trailer) {
            if (!java.util.Objects.equals(a.element, b.element)) return false;
            a = a.next; b = b.next;
        }
        return true;
    }
    DNode middle() {
        if (isEmpty()) return null;
        DNode slow = header.next, fast = header.next;
        while (fast.next != trailer && fast.next.next != trailer) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}


