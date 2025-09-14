package SortingAlgorithms;

public class BubbleSort implements SortingAlgorithm {
    @Override
    public long sort(int[] arr) {
        int n = arr.length;
        long counter = 0;  // Statement counter

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                counter++;  // Counting comparison
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    counter += 3;  // Counting assignments for swap (temp, arr[j], arr[j + 1])
                }
            }
        }
        return counter;
    }
}

