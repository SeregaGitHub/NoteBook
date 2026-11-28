package recursion;

import java.io.*;

public class BracketGenerator {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {

            int n = Integer.parseInt(reader.readLine());
            char[] builder = new char[n * 2];
            printResult(writer, builder, 0, 0, n, 0);
            
//            StringBuilder builder = new StringBuilder();
//            printResult(writer, builder, n, n);
        }
    }

    private static void printResult(
            BufferedWriter writer, char[] builder, int open, int close, int n, int index
    ) throws IOException {

        if (open == n && close == n) {
            writer.write(builder);
            writer.write("\n");
            return;
        }

        if (open < n) {
            builder[index] = '(';
            printResult(writer, builder, open + 1, close, n, index + 1);
        }

        if (close < open) {
            builder[index] = ')';
            printResult(writer, builder, open, close + 1, n, index + 1);
        }
    }

    /*private static void printResult(
            BufferedWriter writer, StringBuilder builder, int open, int close
    ) throws IOException {

        if (open == 0 && close == 0) {
            writer.write(builder.toString());
            writer.write("\n");
        }

        if (open > 0) {
            builder.append('(');
            printResult(writer, builder, open - 1, close);
        }
        if (close > open) {
            builder.append(')');
            printResult(writer, builder, open, close - 1);
        }
        if (!builder.isEmpty()) builder.deleteCharAt(builder.length() - 1);
    }*/
}
