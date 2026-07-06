public class ThreadClassDemo {
    private static class WorkerThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Worker thread step " + i);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        WorkerThread worker = new WorkerThread();
        worker.start(); // The worker thread starts running independently

        worker.join(); // The main thread pauses here and WAITS for 'worker' to finish

        System.out.println("Main thread finished"); // This only prints after 'worker' is done
    }

}
