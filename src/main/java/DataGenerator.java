import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class DataGenerator {
    public static void main(String[] args) {
        int numArrays = 80;
        String fileName = "arrays80.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            Random random = new Random();
            for (int i = 1; i <= numArrays; i++) {
                int size = 100 * i;
                int[] array = new int[size];
                for (int j = 0; j < size; j++) {
                    array[j] = random.nextInt(10000);
                }
                writer.write(size + "\n");
                for (int j = 0; j < size; j++) {
                    writer.write(array[j] + " ");
                }
                writer.write("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


