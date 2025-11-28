import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Listik listik = new Listik();
        listik.add(4);
        listik.add(5);
        listik.add(1);
        listik.add(7);
        listik.add(8);

        IteratorListik iterator = (IteratorListik) listik.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}