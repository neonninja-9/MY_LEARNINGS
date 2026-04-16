package multithreading;

public class RunnableDemo {
    private static class PrintTask implements Runnable {
        private String taskName;

        PrintTask(String taskName) {
            this.taskName = taskName;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 2; i++) {
                System.out.println(taskName + " iteration " + i);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread first = new Thread(new PrintTask("First thread"));
        Thread second = new Thread(new PrintTask("Second thread"));

        first.start();
        second.start();
        first.join();
        second.join();
    }
}
