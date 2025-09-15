package nikskul.sorting.simple;

import nikskul.sorting.ISorting;

import java.util.Arrays;

public class SelectionSort implements ISorting {
    @Override
    public int[] sort(int[] array) {
        int size = array.length;
        int[] result = Arrays.copyOf(array, size);

        for (int i = size - 1; i >= 0; i--) {
            int maxIndex = 0;
            for (int j = 0; j <= i; j++) {
                if (result[j] > result[maxIndex]) {
                    maxIndex = j;
                }
            }
            swap(result, i, maxIndex);
        }

        return result;
    }
}
