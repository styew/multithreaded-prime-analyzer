package threads;

import java.util.concurrent.atomic.AtomicInteger;

/**Class responsible for activating a Thread to monitor the process of other Threads in relation to
 * reading all numbers in the search for primes. Showing the percentage of the process*/
public class ProgressThread implements Runnable {

    private AtomicInteger progress;
    private int total;
    /**Class constructor*/
    public ProgressThread(AtomicInteger progress, int total) {
        this.progress = progress;
        this.total = total;
    }

    @Override
    /**Essential function that verifies the counting process and displays the percentage of the process on the screen*/
    public void run() {
        while (true) {
            int current = progress.get();
            int percent = (int) (current * (100.0 / total));

            System.out.println("Progress: " + current + " / " + total + " (" + percent + "%)");

            if (current >= total) {
                break;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}