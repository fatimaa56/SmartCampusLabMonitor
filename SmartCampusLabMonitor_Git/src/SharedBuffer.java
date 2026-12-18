public class SharedBuffer {
    private int reading;
    private boolean available = false;
    private boolean finished = false;
    public synchronized void put(int value)
            throws InterruptedException {
        while (available) {
            wait();
        }
        reading = value;
        available = true;
        System.out.println("Producer added reading: " + reading);
        notifyAll();
    }
    public synchronized Integer take()
            throws InterruptedException {

        while (!available && !finished) {
            wait();
        }
        if (finished && !available) {
            return null;
        }
        int value = reading;
        available= false;
        System.out.println("Consumer received reading: " + value);
        notifyAll();
        return value;
    }

    public synchronized void finish() {
        finished = true;
        notifyAll();
    }
}
