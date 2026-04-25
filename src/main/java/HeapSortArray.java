public class HeapSortArray {
    public static long iterations = 0;

    public static void heapSort(int[] arr) {
        int n = arr.length;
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

    private static void heapify(int[] arr, int i, int n) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        iterations++;
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        iterations++;
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, largest, n);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        iterations++;
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

