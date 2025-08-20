class SleepDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (SleepDemo.class) {
                System.out.println("Thread-1 got the lock, going to sleep 2s...");
                try {
                    Thread.sleep(2000); // holds lock during sleep
                } catch (InterruptedException e) {}
                System.out.println("Thread-1 woke up and released lock");
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (SleepDemo.class) {
                System.out.println("Thread-2 got the lock");
            }
        });

        t1.start();
        t2.start();
    }
}