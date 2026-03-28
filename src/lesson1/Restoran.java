package lesson1;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Restoran {
    private String buffer;
    boolean isEmpty = false;

    public Restoran(String buffer) {
        this.buffer = buffer;
    }

    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();

    public void put(String b) {

        lock.lock();
        try{
            while (isEmpty) {
                try {
                    condition.await();
                } catch (InterruptedException e) {
                }
            }
            this.buffer = b;
            isEmpty = true;
            System.out.println( "Oshpaz berdi "+this.buffer );
            condition.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void take() {
        lock.lock();
        try{
            while (!isEmpty) {
                try {
                    condition.await();
                } catch (InterruptedException e) {}
            }
            String res = this.buffer;
            this.buffer = null;
            isEmpty = false;
            System.out.println("ofitssant opldi "+res);
            condition.signalAll();
        }finally {
            lock.unlock();
        }
    }
}
