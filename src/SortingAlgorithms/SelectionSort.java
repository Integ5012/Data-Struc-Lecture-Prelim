package SortingAlgorithms;

public class SelectionSort implements SortingAlgorithm {
    @Override
    public long sort(int[] arr) {
        int n = arr.length;
        long counter = 0;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            counter++;
            for (int j = i + 1; j < n; j++) {
                counter++;
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                    counter++;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
            counter += 3;
        }
        return counter;
    }
}
