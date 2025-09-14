package SortingAlgorithms;

public class InsertionSort implements SortingAlgorithm {
    @Override
    public long sort(int[] arr) {
        int n = arr.length;
        long counter = 0;  // Statement counter

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            counter++;  // Counting assignment for 'key'

            while (j >= 0 && arr[j] > key) {
                counter++;  // Counting comparison
                arr[j + 1] = arr[j];
                j--;
                counter++;  // Counting assignment
            }
            arr[j + 1] = key;
            counter++;  // Counting assignment for 'key'
        }
        return counter;
    }
}

