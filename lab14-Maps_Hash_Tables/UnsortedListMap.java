import java.util.ArrayList;

public class UnsortedListMap<K, V> implements MapADT<K, V> {
    private ArrayList<Entry<K, V>> list = new ArrayList<>();
    private int findEntryIndex(K key) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getKey().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    public int size() { return list.size(); }
    public boolean isEmpty() { return list.isEmpty(); }

    public V get(K key) {
        int i = findEntryIndex(key);
        return (i != -1) ? list.get(i).getValue() : null;
    }

    public V remove(K key) {
        int i = findEntryIndex(key);
        if (i != -1) {
            V oldValue = list.get(i).getValue();
            list.remove(i);
            return oldValue;
        }
        return null;
    }

    public V put(K key, V value) {
        // 1. Search for existing key.
        int i = findEntryIndex(key);

        // 2. If found, update the value and return the old value.
        if (i != -1) {
            V oldValue = list.set(i, new Entry<>(key, value)).getValue();
            return oldValue;
        }

        // 3. If not found, add a new entry and return null.
        list.addLast(new Entry<>(key, value));
        return null;
    }
}
