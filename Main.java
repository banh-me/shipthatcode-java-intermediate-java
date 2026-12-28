import java.util.concurrent.atomic.AtomicInteger;

public class Main {

  public static void main(String[] args) throws InterruptedException {
    AtomicInteger counter = new AtomicInteger(0);

    Runnable inc =
        () -> {
          for (int i = 0; i < 250; i++) {
            counter.incrementAndGet();
          }
        };

    Thread[] threads = new Thread[4];
    for (int i = 0; i < 4; i++) {
      threads[i] = new Thread(inc);
      threads[i].start();
    }

    for (Thread thread : threads) {
      thread.join();
    }

    System.out.println(counter);
  }
}
