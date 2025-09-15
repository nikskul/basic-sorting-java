package nikskul.sorting.advanced;

import nikskul.sorting.ISorting;

public class MergeSort implements ISorting {
    @Override
    public int[] sort(int[] array) {
        return mergeSort(array, 0, array.length - 1);
    }

    private int[] mergeSort(int[] result, int l, int r) {
        if (l == r) {
            return new int[] { result[l] };
        }
        int mid = l + (r - l) / 2;
        int[] arr1 = mergeSort(result, l, mid);
        int[] arr2 = mergeSort(result, mid + 1, r);
        return merge(arr1, arr2);
    }

    private int[] merge(int[] arr1, int[] arr2) {
        int l = 0;
        int r = 0;
        int[] result = new int[arr1.length + arr2.length];
        for (int i = 0; i < result.length; i++) {
            if (l > arr1.length - 1)
                result[i] = arr2[r++];
            else if (r > arr2.length - 1)
                result[i] = arr1[l++];
            else
                result[i] = arr1[l] < arr2[r]
                    ? arr1[l++]
                    : arr2[r++];
        }
        return result;
    }
}
