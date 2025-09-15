package nikskul.sorting.advanced;

import nikskul.sorting.ISorting;

import java.util.Comparator;
import java.util.TreeMap;

public class CountingSort implements ISorting {
    @Override
    public int[] sort(int[] array) {
        int size = array.length;
        int[] result = new int[size];

        TreeMap<Integer, Integer> counts = new TreeMap<>(
            Comparator.comparing(Integer::intValue)
        );

        for (int i = 0; i < size; i++) {
            int key = array[i];
            int value = counts.getOrDefault(key, 0);
            counts.put(key, ++value);
        }

        int i = 0;
        for (var entry : counts.entrySet()) {
            Integer key = entry.getKey();
            int r = entry.getValue();
            while (r-- > 0) {
                result[i++] = key;
            }
        }

        return result;
    }
}
