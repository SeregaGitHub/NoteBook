package multithreading.l_c.a;

import java.util.concurrent.Semaphore;

public class Foo {

    private final Semaphore semaphoreAfterFirst = new Semaphore(0);
    private final Semaphore semaphoreAfterSecond = new Semaphore(0);

    public Foo() {

    }

    public void first(Runnable printFirst) throws InterruptedException {

        // printFirst.run() outputs "first". Do not change or remove this line.
        try {
            printFirst.run();
        } finally {
            semaphoreAfterFirst.release();
        }
    }

    public void second(Runnable printSecond) throws InterruptedException {
        semaphoreAfterFirst.acquire();
        // printSecond.run() outputs "second". Do not change or remove this line.
        try {
            printSecond.run();
        } finally {
            semaphoreAfterSecond.release();
        }
    }

    public void third(Runnable printThird) throws InterruptedException {
        semaphoreAfterSecond.acquire();
        // printThird.run() outputs "third". Do not change or remove this line.
        printThird.run();
    }
}
