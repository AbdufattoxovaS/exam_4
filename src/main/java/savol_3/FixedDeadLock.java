package savol_3;

public class FixedDeadLock {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1 lock1 ni oldi");

                synchronized (lock2) {
                    System.out.println("Thread1 lock2 ni oldi");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread2 lock1 ni oldi");

                synchronized (lock2) {
                    System.out.println("Thread2 lock2 ni oldi");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
