package savol_1;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main1 {


    public static void main(String[] args) throws InterruptedException {

        Lock lock = new ReentrantLock();
        Runnable runnable = () -> {
            lock.lock();
            try {
                for (int i = 0; i <= 20; i++) {
                    System.out.println(Thread.currentThread().getName() + " -> " + i);
                }
            } finally {
                lock.unlock();
            }
        };

        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);

        thread1.start();
        thread2.start();



        }


    }

