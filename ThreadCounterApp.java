package ThreadCounterApp;

public class ThreadCounterApp {

    private static final Object lock = new Object();
    private static boolean firstDone = false;

    public static void main(String[] args) {

        Thread countUpThread = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                synchronized (lock) {
                    System.out.println("Count Up: " + i);
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            synchronized (lock) {
                firstDone = true;
                lock.notifyAll();
            }
        });

        Thread countDownThread = new Thread(() -> {
            synchronized (lock) {
                while (!firstDone) {
                    try {
                        lock.wait();  // wait for count-up to finish
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }

            for (int i = 20; i >= 0; i--) {
                synchronized (lock) {
                    System.out.println("Count Down: " + i);
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        countUpThread.start();
        countDownThread.start();
    }
}
