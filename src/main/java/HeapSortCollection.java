import java.util.ArrayList;

public class HeapSortCollection {
    public static long iterations = 0;

    public static void heapSort(ArrayList<Integer> arr) {
        int n = arr.size();
        for (int i = n / 2 - 1; i >= 0; i--) {
            iterations++;
            heapify(arr, i, n);
        }
        for (int i = n - 1; i > 0; i--) {
            iterations++;
            swap(arr, 0, i);
            heapify(arr, 0, i);
        }
    }

    private static void heapify(ArrayList<Integer> arr, int i, int n) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        iterations++;
        if (left < n && arr.get(left) > arr.get(largest)) {
            largest = left;
        }

        iterations++;
        if (right < n && arr.get(right) > arr.get(largest)) {
            largest = right;
        }

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, largest, n);
        }
    }

    private static void swap(ArrayList<Integer> arr, int i, int j) {
        iterations++;
        int temp = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, temp);
    }
}

