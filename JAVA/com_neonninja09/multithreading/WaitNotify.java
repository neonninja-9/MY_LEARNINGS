package multithreading;

public class WaitNotify {
    
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        // Producer Thread
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                resource.produce(i);
                try { Thread.sleep(500); } catch (Exception e) {} // Simulate delay
            }
        });

        // Consumer Thread
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                resource.consume();
                try { Thread.sleep(1000); } catch (Exception e) {} // Simulate delay
            }
        });

        producer.start();
        consumer.start();
    }
}
