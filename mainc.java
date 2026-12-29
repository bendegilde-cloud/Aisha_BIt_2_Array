package CircularLinkedList;

public class mainc {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist = new CircularLinkedList<Integer>();        clist.addFirst(20);
        clist.addFirst(40);
        clist.addFirst(30);
        clist.addFirst(50);

        System.out.println(clist.getFirst()); // سيطبع: 50
        System.out.println(clist.getLast());  // سيطبع: 10
    }
}