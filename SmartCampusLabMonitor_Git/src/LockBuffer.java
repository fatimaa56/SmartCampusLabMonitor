import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
public class LockBuffer {
    private int reading;
    private boolean available = false;
    private boolean finished = false;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition bufferChanged = lock.newCondition();
    public void put(int value) throws InterruptedException {
        lock.lock();
        try {
            while (available) {
                bufferChanged.await();
            }
            reading = value;
            available = true;
            System.out.println("Lock Producer added: " + reading);
            bufferChanged.signalAll();
        } finally {
            lock.unlock();
        }
    }
    public Integer take() throws InterruptedException {
        lock.lock();
        try {
            while (!available && !finished) {
                bufferChanged.await();
            }
            if (finished && !available) {
                return null;
            }
            int value = reading;
            available = false;
            System.out.println("Lock Consumer received: " + value);
            bufferChanged.signalAll();
            return value;
        } finally {
            lock.unlock();
        }
    }
    public void finish() {
        lock.lock();
        try {
            finished = true;
            bufferChanged.signalAll();
        } finally {
            lock.unlock();
        }
    }
}
