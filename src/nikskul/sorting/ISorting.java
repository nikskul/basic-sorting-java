package nikskul.sorting;

public interface ISorting {
    int[] sort(int[] array);

    default String name() {
        return this.getClass().getSimpleName();
    }

    default void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
