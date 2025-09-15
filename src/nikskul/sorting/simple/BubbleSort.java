package nikskul.sorting.simple;

import nikskul.sorting.ISorting;

import java.util.Arrays;

public class BubbleSort implements ISorting {
    @Override
    public int[] sort(int[] array) {
        int size = array.length;
        int[] result = Arrays.copyOf(array, size);

        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size - 1; ++j) {
                if (result[j] > result[j + 1]) {
                    swap(result, j, j + 1);
                }
            }
        }
        return result;
    }
}
