package nikskul.sorting;

import nikskul.sorting.advanced.CountingSort;
import nikskul.sorting.advanced.MergeSort;
import nikskul.sorting.simple.BubbleSort;
import nikskul.sorting.simple.InsertionSort;
import nikskul.sorting.simple.SelectionSort;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {

    record TestCase(int[] arr) {
        boolean verify(int[] array) {
                int[] copy = Arrays.copyOf(arr, arr.length);
                Arrays.sort(copy);
                return Arrays.equals(copy, array);
            }
        }

    public static void main(String[] args) {
        new Main().test();
    }

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN= "\u001B[32m";
    public static final String ANSI_RED= "\u001B[31m";


    void test() {
        List<TestCase> testCases = getTestCases();

        List<ISorting> sortingList = new ArrayList<>();
        sortingList.add(new BubbleSort());
        sortingList.add(new InsertionSort());
        sortingList.add(new SelectionSort());
        sortingList.add(new CountingSort());
        sortingList.add(new MergeSort());

        // common tests
        StringBuilder builder = new StringBuilder();
        for (ISorting sorting : sortingList)
            for (TestCase testCase : testCases) {
                addResultToBuilder(sorting, testCase, builder);
            }
        System.out.println(builder);

        // Big test
        int bigSize = 100_000;
        int[] bigTestArray = new int[bigSize];
        Random r = new Random();
        for (int i = 0; i < bigSize; i++) {
            bigTestArray[i] = r.nextInt();
        }
        for (ISorting sorting : sortingList.reversed()) {
            builder = new StringBuilder();
            addResultToBuilder(sorting, new TestCase(bigTestArray), builder);
            System.out.print(builder);
        }
    }

    private static void addResultToBuilder(ISorting sorting, TestCase testCase, StringBuilder builder) {
        Long start = System.nanoTime();
        int[] sorted = sorting.sort(testCase.arr());
        Long end = System.nanoTime();
        Duration duration = Duration.ofNanos(end - start);
        builder.append(testCase.verify(sorted)
                ? ANSI_GREEN + "PASSED" + ANSI_RESET
                : ANSI_RED + "FAILED" + ANSI_RESET)
            .append(": ").append(duration.toSecondsPart()).append("s ")
            .append(duration.toMillisPart()).append("ms ")
            .append(duration.getNano()).append("ns")
            .append(System.lineSeparator())
            .append(" ").append(sorting.name());
        if (testCase.arr().length < 10) {
            builder.append(" source = ").append(Arrays.toString(testCase.arr()))
                .append(", actual  = ").append(Arrays.toString(sorted));
        }
        builder.append(System.lineSeparator());
    }

    private static List<TestCase> getTestCases() {
        List<TestCase> testCases = new ArrayList<>();
        testCases.add(new TestCase(new int[]{-1, -1, -1, -3, -3, -3, -2, -2}));
        testCases.add(new TestCase(new int[]{-1, -2, -1, -3, -3, -3, -2, -1}));
        testCases.add(new TestCase(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}));
        testCases.add(new TestCase(new int[]{9, 2, 3, 4, 5, 6, 7, 8, 1}));
        testCases.add(new TestCase(new int[]{1, 2, 3, 4, 5, 6, 7, 9, 8}));
        testCases.add(new TestCase(new int[]{2, 1, 3, 4, 5, 6, 7, 8, 9}));
        testCases.add(new TestCase(new int[]{1, 2, 3, 4, 9, 6, 7, 8, 5}));
        testCases.add(new TestCase(new int[]{5, 2, 3, 4, 1, 6, 7, 8, 9}));
        testCases.add(new TestCase(new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1}));
        testCases.add(new TestCase(new int[]{1, 3, -3, 0, -2, -1, 2}));
        testCases.add(new TestCase(new int[]{0, 0, 1, 0, 0}));
        testCases.add(new TestCase(new int[]{1, -1}));
        testCases.add(new TestCase(new int[]{-1, 1}));
        testCases.add(new TestCase(new int[]{0}));
        return testCases;
    }
}
