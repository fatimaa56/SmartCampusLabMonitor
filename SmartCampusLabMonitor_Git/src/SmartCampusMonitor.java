public class SmartCampusMonitor {
    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println(" SMART CAMPUS LAB MONITORING SYSTEM");
        System.out.println("==================================");
        System.out.println("File Location: " + System.getProperty("user.dir"));
        ActivityLogger.log("Monitoring system started.");
        SharedBuffer buffer = new SharedBuffer();
        SensorProducer producer = new SensorProducer(buffer);
        AlertConsumer consumer = new AlertConsumer(buffer);
        producer.setName("Sensor-Producer");
        consumer.setName("Alert-Consumer");
        consumer.start();
        producer.start();
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
            Thread.currentThread().interrupt();
        }
        ActivityLogger.log("Monitoring system stopped.");
        System.out.println("==================================");
        System.out.println(" MONITORING SYSTEM STOPPED");
        System.out.println("==================================");
    }
}
