import java.util.Iterator;
import java.util.LinkedList;

// Insert: O(n) | RemoveMin: O(1)
public class SortedListPQ<K extends Comparable<K>, V> implements PriorityQueue<K, V> {
    private LinkedList<MyEntry<K, V>> list = new LinkedList<>();

    public boolean isEmpty() { return list.isEmpty(); }

    public void insert(K key, V value) {
        MyEntry<K, V> newEntry = new MyEntry<>(key, value);

        int i = 0;

        // iterate the list
        for (MyEntry<K, V> entry : list) {
            if (entry.compareTo(newEntry) > 0) { // if current entry > new entry by key
                list.add(i, newEntry);
                break;
            }
            i++;
        }

        // Default insert at end if it's the largest
        if (i == list.size())
            list.addLast(newEntry);
    }

    public MyEntry<K, V> min() {
        return isEmpty() ? null : list.getFirst(); // O(1)
    }

    public MyEntry<K, V> removeMin() {
        return isEmpty() ? null : list.removeFirst(); // O(1)
    }
}
