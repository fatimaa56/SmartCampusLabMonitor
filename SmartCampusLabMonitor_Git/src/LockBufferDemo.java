public class LockBufferDemo {
    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println(" REENTRANT LOCK DEMONSTRATION");
        System.out.println("==================================");
        LockBuffer buffer = new LockBuffer();
        Thread consumer = new Thread(() -> {
            try {
                Integer value;
                while ((value = buffer.take()) != null) {
                    System.out.println(
                        "Lock Consumer processed: " + value + "W"
                    );
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Lock-Consumer");
        Thread producer = new Thread(() -> {
            try {
                int[] readings = {150, 280, 420, 550};
                for (int value : readings) {
                    Thread.sleep(1000);
                    buffer.put(value);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                buffer.finish();
            }
        }, "Lock-Producer");
        consumer.start();
        producer.start();
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("==================================");
        System.out.println(" REENTRANT LOCK TEST COMPLETED");
        System.out.println("==================================");
    }
}
