package multithreading.l_c.a;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        int[][] permutations = {
                {1, 2, 3}, {1, 3, 2},
                {2, 1, 3}, {2, 3, 1},
                {3, 1, 2}, {3, 2, 1}
        };

        for (int[] p : permutations) {
            System.out.print("order " + java.util.Arrays.toString(p) + " -> ");
            runTest(p);
        }
    }

    static void runTest(int[] order) throws InterruptedException {
        Foo foo = new Foo();
        List<Thread> threads = new ArrayList<>();

        for (int n : order) {
            Thread t = switch (n) {
                case 1 -> new Thread(() -> {
                    try { foo.first(() -> System.out.print("first")); }
                    catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                });
                case 2 -> new Thread(() -> {
                    try { foo.second(() -> System.out.print("second")); }
                    catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                });
                case 3 -> new Thread(() -> {
                    try { foo.third(() -> System.out.print("third")); }
                    catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                });
                default -> throw new IllegalArgumentException();
            };
            threads.add(t);
        }

        // Стартуем в "плохом" порядке — ОС всё равно может переставить
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();

        System.out.println();
    }
}
