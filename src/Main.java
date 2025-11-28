import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        //region listik
        /*Listik listik = new Listik();
        listik.add(4);
        listik.add(5);
        listik.add(1);
        listik.add(7);
        listik.add(8);

        IteratorListik iterator = (IteratorListik) listik.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }**/
        //endregion
        MyLinkedList linked =  new MyLinkedList();
        linked.addFirst(10);
        linked.addFirst(20);
        linked.addFirst(30);
        linked.addFirst(40);
        linked.addFirst(50);

        System.out.println(linked.toString());
        LinkedListIterator iterator = new LinkedListIterator(linked);

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

    }
}