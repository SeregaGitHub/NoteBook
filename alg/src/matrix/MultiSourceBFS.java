package matrix;

import java.io.*;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class MultiSourceBFS {
    public static void main(String[] args) throws IOException {
/*
        Определить минимальное количество ходов (по вертикале и горизонтале)
      за которое из D можно обойти все S. Если это невозможно: вывести -1.

2 2
D*
*S
        -1

3 5
D****
SSSSS
****D
         3

5 5
D****
SSDSD
*****
SSSSS
****D
         5
 */
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {

            int[] data = readNumbersToArray(reader);
            int n = data[0];
            int m = data[1];

            char[][] matrix = new char[n][m];
            int[][] dist = createDistMatrix(n, m);
            Queue<DinoPoint> queue = new ArrayDeque<>();

            int studentsCount = fillMatrix(reader, matrix, dist, queue, n, m);

            if (studentsCount == 0) {
                writer.write("0");
            } else {
                int[] result = getResult(matrix, dist, queue, n, m);
                String answer = studentsCount == result[0] ? String.valueOf(result[1]) : "-1";
                writer.write(answer);
            }
        }
    }

    private static int[] getResult(char[][] matrix, int[][] dist, Queue<DinoPoint> queue, int n, int m) {

        int[] newNArr = {-1, 0, 1, 0};
        int[] newMArr = {0, 1, 0, -1};

        int result = 0;
        int time = 0;

        while (!queue.isEmpty()) {
            DinoPoint dino = queue.poll();

            for (int i = 0; i < 4; i++) {
                int newN = dino.n() + newNArr[i];
                int newM = dino.m() + newMArr[i];

                if ((newN >= 0 && newN < n) && (newM >= 0 && newM < m) &&
                        dist[newN][newM] == -1 && matrix[newN][newM] != '*') {

                    queue.add(new DinoPoint(newN, newM));
                    dist[newN][newM] = dist[dino.n()][dino.m()] + 1;

                    if (matrix[newN][newM] == 'S') {
                        time = Math.max(time, dist[newN][newM]);
                        result++;
                    }
                }
            }
        }
        return new int[]{result, time};
    }

    private static int fillMatrix(
            BufferedReader reader, char[][] matrix, int[][] dist, Queue<DinoPoint> queue, int n, int m
    ) throws IOException {

        int studentsCount = 0;

        for (int i = 0; i < n; i++) {
            String line = reader.readLine();
            for (int j = 0; j < m; j++) {
                matrix[i][j] = line.charAt(j);

                if (matrix[i][j] == 'D') {
                    queue.add(new DinoPoint(i, j));
                    dist[i][j] = 0;
                } else if (matrix[i][j] == 'S') studentsCount++;
            }
        }

        return studentsCount;
    }

    private static int[][] createDistMatrix(int n, int m) {

        int[][] dist = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
        }

        return dist;
    }

    private static int[] readNumbersToArray(BufferedReader reader) throws IOException {
        String str = reader.readLine();
        if (str == null || str.isBlank()) return new int[0];
        return Arrays.stream(str.split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    record DinoPoint(int n, int m) {}
}


