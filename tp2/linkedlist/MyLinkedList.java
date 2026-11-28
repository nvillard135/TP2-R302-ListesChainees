package tp2.linkedlist;
public class MyLinkedList<T> extends java.util.AbstractSequentialList<T> {
    private static class Node<E> {
        E elem; Node<E> prev, next;
        Node(E e, Node<E> p, Node<E> n) { elem = e; prev = p; next = n; }
    }
    private Node<T> header = new Node<>(null, null, null);
    private Node<T> trailer = new Node<>(null, header, null);
    private int size = 0;
    public MyLinkedList() { header.next = trailer; }
    public int size() { return size; }
    public java.util.ListIterator<T> listIterator(int index) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        Node<T> curr = header.next;
        for (int i = 0; i < index; i++) curr = curr.next;
        final Node<T> start = curr;
        return new java.util.ListIterator<T>() {
            Node<T> nextNode = start, lastRet = null; int idx = index;
            public boolean hasNext() { return nextNode != trailer; }
            public T next() { lastRet = nextNode; nextNode = nextNode.next; idx++; return lastRet.elem; }
            public boolean hasPrevious() { return nextNode.prev != header; }
            public T previous() { nextNode = nextNode.prev; lastRet = nextNode; idx--; return lastRet.elem; }
            public int nextIndex() { return idx; }
            public int previousIndex() { return idx - 1; }
            public void remove() {
                if (lastRet == null) throw new IllegalStateException();
                lastRet.prev.next = lastRet.next;
                lastRet.next.prev = lastRet.prev;
                if (nextNode == lastRet) nextNode = lastRet.next;
                else idx--;
                size--;
                lastRet = null;
                }
            public void set(T e) {
                if (lastRet == null) throw new IllegalStateException();
                lastRet.elem = e;
            }
            public void add(T e) {
                Node<T> p = nextNode.prev, n = new Node<>(e, p, nextNode);
                p.next = n; nextNode.prev = n;
                size++; idx++; lastRet = null;
            }
        };
    }
}