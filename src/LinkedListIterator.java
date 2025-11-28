import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedListIterator implements Iterator<Integer> {

    private MyLinkedList.Node currentNode;

    public LinkedListIterator(MyLinkedList linkedList) {
        this.currentNode = linkedList.getHead();
    }

    @Override
    public boolean hasNext() {
        return currentNode != null;
    }

    @Override
    public Integer next() throws NoSuchElementException {
        if (currentNode == null) {
            throw new NoSuchElementException();
        }

        MyLinkedList.Node temp = currentNode;
        currentNode = currentNode.next;
        return temp.value;
    }
}
