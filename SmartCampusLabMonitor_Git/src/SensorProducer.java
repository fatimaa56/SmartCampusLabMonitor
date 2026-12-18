public class SensorProducer extends Thread {
    private SharedBuffer buffer;
    public SensorProducer(SharedBuffer buffer) {
        this.buffer = buffer;
    }
    @Override
    public void run() {
        int[] readings = {120, 180, 250, 450, 520};
        System.out.println("Sensor Producer started.");
        try {
            for (int value : readings) {
                Thread.sleep(1000);
                buffer.put(value);
                ActivityLogger.log("Produced electricity reading: " + value + "W");
            }
        } catch (InterruptedException e) {
            System.out.println("Producer interrupted.");
            Thread.currentThread().interrupt();
        } finally {
            buffer.finish();
            System.out.println("Sensor Producer stopped.");
        }
    }
}
