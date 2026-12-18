public class AlertConsumer extends Thread {
    private SharedBuffer buffer;
    private static final int HIGH_POWER_THRESHOLD = 300;
    public AlertConsumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }
    @Override
    public void run() {
        System.out.println("Alert Consumer started.");
        try {
            Integer value;
            while ((value = buffer.take()) != null) {
            	if (value > HIGH_POWER_THRESHOLD) {
                    System.out.println(
                        "HIGH POWER ALERT! Consumption: "
                        + value + "W"
                    );
                    ActivityLogger.log("HIGH POWER ALERT: " + value + "W");
                } else {
                    System.out.println(
                        "Normal consumption: " + value + "W"
                    );
                } ActivityLogger.log("Consumed electricity reading: " + value + "W");
            }

        } catch (InterruptedException e) {
            System.out.println("Consumer interrupted.");
            Thread.currentThread().interrupt();
        }
        System.out.println("Alert Consumer stopped.");
    }
}

