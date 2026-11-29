package tp2.linkedlist;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        Top10 t = new Top10();
        int[] scores = {12, 45, 3, 90, 5, 75, 60, 81, 20, 95, 50, 10, 110};
        for (int s : scores) {
            t.addScore(s);
        }
        System.out.println("top10: " + t.top);

        SinglyListClass l1 = new SinglyListClass();
        System.out.println("vide: " + l1.isEmpty());
        l1.addFirst(1);
        l1.addLast(2);
        l1.addLast(3);
        System.out.println("retire: " + l1.removeFirst() + ", taille: " + l1.size() + ", first: " + l1.first() + ", last: " + l1.last());
        l1.addLast(4);
        l1.reverse();
        System.out.println("apres reverse >first: " + l1.first() + ", last: " + l1.last());
        l1.swapNodes(l1.first() != null ? null : null, null);

        DLinkedList l2 = new DLinkedList();
        System.out.println("vide: " + l2.isEmpty());
        l2.addFirst(10);
        l2.addLast(20);
        l2.addLast(30);
        System.out.println("retire: " + l2.removeFirst() + ", taille: " + l2.size() + ", first: " + l2.first() + ", last: " + l2.last());
        l2.addLast(40);
        System.out.println("middle: " + l2.middle().element);

        DLinkedList l3 = new DLinkedList();
        l3.addLast(20);
        l3.addLast(30);
        l3.addLast(40);
        System.out.println("equals l2/l3: " + l2.equals(l3));
        
        DLinkedList l4 = DLinkedList.concat(l2, l3);
        System.out.println("concat taille: " + l4.size() + ", first: " + l4.first() + ", last: " + l4.last());

        MyLinkedList<String> ml = new MyLinkedList<>();
        ListIterator<String> it = ml.listIterator();
        it.add("a");
        it.add("b");
        it.add("c");
        it.previous();
        it.set("B");
        System.out.println("iterateur taille: " + ml.size() + ", contenu: " + ml);
    }
}