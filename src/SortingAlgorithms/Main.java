package SortingAlgorithms;

import java.util.Arrays;
import java.util.Random;

public class Main {

    //data should be in ascending order
    public static int[] generateBestCaseData(int size) {
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = i + 1;
        }
        return data;
    }

    //data should be in descending order
    public static int[] generateWorstCaseData(int [] dataset) {
        int[] descending = dataset.clone();
        for (int i = 0; i < descending.length / 2; i++) {
            int temp = descending[i];
            descending[i] = descending[descending.length - i - 1];
            descending[descending.length - i - 1] = temp;
        }
        return descending;
    }

    //data should be shuffled or random
    public static int[] generateAverageCaseData(int [] dataset) { // method for creating a random data set
        int[] shuffled = dataset.clone();
        Random random = new Random();
        for (int i = shuffled.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = shuffled[i];
            shuffled[i] = shuffled[j];
            shuffled[j] = temp;
        }
        return shuffled;
    }

    public static void main(String[] args) {
        int[] sizes = {10000, 50000, 200000, 500000, 1000000};
        SortingAlgorithm bubbleSort = new BubbleSort();
        SortingAlgorithm insertionSort = new InsertionSort();
        SortingAlgorithm selectionSort = new SelectionSort();

        for (int size : sizes) {  // Loop through different data sizes
            System.out.println("Data Size: " + size);  // Display the current data size (e.g., 10k, 50k, 200k, 500k, 1m)

            // ---- Best-case Scenario ----
            int[] bestCaseData = generateBestCaseData(size);
            System.out.println(" Best-Case                        No. of Executed Statements");
            System.out.printf("  Bubble Sort Best Case:                %-20d\n", bubbleSort.sort(Arrays.copyOf(bestCaseData, bestCaseData.length)));
            System.out.printf("  Insertion Sort Best Case:             %-20d\n", insertionSort.sort(Arrays.copyOf(bestCaseData, bestCaseData.length)));
            System.out.printf("  Selection Sort Best Case:             %-20d\n", selectionSort.sort(Arrays.copyOf(bestCaseData, bestCaseData.length)));

            // ---- Worst-case Scenario ----
            int[] worstCaseData = generateWorstCaseData(bestCaseData);
            System.out.println("\nWorst-Case");
            System.out.printf("  Bubble Sort Worst Case:               %-20d\n", bubbleSort.sort(Arrays.copyOf(worstCaseData, worstCaseData.length)));
            System.out.printf("  Insertion Sort Worst Case:            %-20d\n", insertionSort.sort(Arrays.copyOf(worstCaseData, worstCaseData.length)));
            System.out.printf("  Selection Sort Worst Case:            %-20d\n", selectionSort.sort(Arrays.copyOf(worstCaseData, worstCaseData.length)));

            // ---- Average-case Scenario ----
            int[] averageCaseData = generateAverageCaseData(bestCaseData);
            System.out.println("\nAverage-Case");
            System.out.printf("  Bubble Sort Average Case:             %-20d\n", bubbleSort.sort(Arrays.copyOf(averageCaseData, averageCaseData.length)));
            System.out.printf("  Insertion Sort Average Case:          %-20d\n", insertionSort.sort(Arrays.copyOf(averageCaseData, averageCaseData.length)));
            System.out.printf("  Selection Sort Average Case:          %-20d\n", selectionSort.sort(Arrays.copyOf(averageCaseData, averageCaseData.length)));

            System.out.println("============================================================");  // Blank line for spacing between different data sizes
        }
    }
}

