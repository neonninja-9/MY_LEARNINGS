package multithreading;

public class SharedResource {
    private int data;
    private boolean hasData = false; // Flag to track state

    // Called by the Producer thread
    public synchronized void produce(int value) {
        // 1. If there is already data, wait until the consumer takes it
        while (hasData) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // 2. Produce the new value
        this.data = value;
        this.hasData = true;
        System.out.println("Produced: " + value);

        // 3. Notify the consumer thread that data is ready
        notify();
    }

    // Called by the Consumer thread
    public synchronized void consume() {
        // 1. If there is no data, wait for the producer to make some
        while (!hasData) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // 2. Consume the value
        System.out.println("Consumed: " + data);
        this.hasData = false;

        // 3. Notify the producer thread that the buffer is empty
        notify();
    }
}
