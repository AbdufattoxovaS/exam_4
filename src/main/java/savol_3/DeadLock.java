package savol_3;

public class DeadLock {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException {

        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1 lock1 ni oldi");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread1 lock2 ni kutvotti");

                synchronized (lock2) {
                    System.out.println("Thread1 ikkala lockni oldi");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread2 lock2 ni oldi");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread2 lock1 ni kutvotti");

                synchronized (lock1) {
                    System.out.println("Thread2 ikkala lockni oldi");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
