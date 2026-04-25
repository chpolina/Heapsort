import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException {
        String filename = "arrays80.txt";
        ArrayList<int[]> arrays = readInput(filename);

        System.out.println("Массивы: ");
        for (int[] arr : arrays) {
            int[] copy = Arrays.copyOf(arr, arr.length);
            HeapSortArray.iterations = 0;
            long start = System.nanoTime();
            HeapSortArray.heapSort(copy);
            long end = System.nanoTime();
            long time = end - start;
            System.out.println("Размер: " + copy.length + "; время (наносекунды): " + time + "; количество итераций: "
                    + HeapSortArray.iterations);
        }

        System.out.println();
        System.out.println("Коллекции: ");
        for (int[] arr : arrays) {
            ArrayList<Integer> list = new ArrayList<>();
            for (int x : arr) {
                list.add(x);
            }
            HeapSortCollection.iterations = 0;
            long start = System.nanoTime();
            HeapSortCollection.heapSort(list);
            long end = System.nanoTime();
            long time = end - start;
            System.out.println("Размер: " + list.size() + "; время (наносекунды): " + time + "; количество итераций: "
                    + HeapSortCollection.iterations);
        }

    }

    public static ArrayList<int[]> readInput(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        ArrayList<int[]> arrays = new ArrayList<int[]>();

        String line = reader.readLine();
        while (line != null) {
            int size = Integer.parseInt(line);
            int[] arr = new int[size];
            line = reader.readLine();
            String[] values = line.split(" ");
            for (int i = 0; i < size; i++) {
                arr[i] = Integer.parseInt(values[i]);
            }
            arrays.add(arr);
            line = reader.readLine();
        }
        reader.close();
        return arrays;
    }
}


