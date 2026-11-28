package tp2.linkedlist;
public class Top10 {
    java.util.List<Integer> top = new MyLinkedList<>();
    void addScore(int s) {
        int i = 0;
        while (i < top.size() && top.get(i) >= s) i++;
        if (i < 10) { top.add(i, s); if (top.size() > 10) top.remove(10); }
    }
}