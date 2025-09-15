package nikskul.sorting.simple;

import nikskul.sorting.ISorting;

import java.util.Arrays;

public class InsertionSort implements ISorting {
    @Override
    public int[] sort(int[] array) {
        int size = array.length;
        int[] result = new int[size];
        Arrays.fill(result, Integer.MAX_VALUE);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= i; j++) {
                if (array[i] <= result[j]) {
                    insert(result, array[i], j);
                    break;
                }
            }
        }

        return result;
    }

    private void insert(int[] result, int val, int index) {
        int prev = result[index];
        result[index] = val;
        for (int i = index + 1; i < result.length; i++) {
            int curr = result[i];
            result[i] = prev;
            prev = curr;
        }
    }
}
