public class philosopher {
    public static void main(String[] args) throws Exception {
        int numOfPhilosophers = 5;
        PhilosopherWorker[] philosophers = new PhilosopherWorker[numOfPhilosophers];
        Object[] forks = new Object[numOfPhilosophers];

        // Initialize forks
        for (int i = 0; i < forks.length; i++) {
            forks[i] = new Object();
        }

        // Initialize philosophers
        for (int i = 0; i < philosophers.length; i++) {
            Object leftFork = forks[i];
            Object rightFork = forks[(i + 1) % forks.length];

            // To avoid deadlock, let the last philosopher pick up the right fork first.
            // This breaks the circular wait condition.
            if (i == philosophers.length - 1) {
                philosophers[i] = new PhilosopherWorker(rightFork, leftFork);
            } else {
                philosophers[i] = new PhilosopherWorker(leftFork, rightFork);
            }

            Thread t = new Thread(philosophers[i], "Philosopher " + (i + 1));
            t.start();
        }
    }
}

class PhilosopherWorker implements Runnable {
    private Object leftFork;
    private Object rightFork;

    public PhilosopherWorker(Object leftFork, Object rightFork) {
        this.leftFork = leftFork;
        this.rightFork = rightFork;
    }

    private void doAction(String action) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " " + action);
        // Simulate time taken to think or eat
        Thread.sleep((int) (Math.random() * 100));
    }

    @Override
    public void run() {
        try {
            while (true) {
                // Thinking
                doAction(": Thinking");
                
                synchronized (leftFork) {
                    doAction(": Picked up left fork");
                    
                    synchronized (rightFork) {
                        // Eating
                        doAction(": Picked up right fork - eating");
                        
                        doAction(": Put down right fork");
                    }
                    
                    // Put down left fork and back to thinking
                    doAction(": Put down left fork. Back to thinking");
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }
}