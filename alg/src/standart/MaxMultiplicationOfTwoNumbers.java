package standart;

import java.io.*;
import java.util.Arrays;

public class MaxMultiplicationOfTwoNumbers {
// Дан список, заполненный произвольными целыми числами.
// Найдите в этом списке два числа, произведение которых максимально.
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {

            int[] data = readLine(reader);
            int[] result = getResult(data);

            writer.write(String.valueOf(result[0]));
            writer.write(" ");
            writer.write(String.valueOf(result[1]));
        }
    }

    private static int[] getResult(int[] data) {

        if (data.length == 2) {
            if (data[0] > data[1]) swap(data);
            return data;
        }

        int[] min = {0, 0};
        int[] max = {0, 0};

        for (int i : data) {
            if (i < min[1]) {
                min[1] = i;
                if (min[1] < min[0]) swap(min);
            } else if (i > max[0]) {
                max[0] = i;
                if (max[0] > max[1]) swap(max);
            }
        }

        long minResult = (long) min[0] * min[1];
        long maxResult = (long) max[0] * max[1];

        return maxResult >= minResult ? max : min;
    }

    private static void swap(int[] array) {
        int buffer = array[0];
        array[0] = array[1];
        array[1] = buffer;
    }

    private static int[] readLine(BufferedReader reader) throws IOException {
        return Arrays.stream(reader.readLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}
