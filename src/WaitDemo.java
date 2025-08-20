class WaitDemo {
    public static void main(String[] args) {
        Object lock = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Thread-1 waiting...");
                try {
                    lock.wait(); // releases lock
                } catch (InterruptedException e) {}
                System.out.println("Thread-1 resumed after notify");
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Thread-2 acquired lock, notifying...");
                lock.notify(); // wakes t1
            }
        });

        t1.start();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        t2.start();
    }
}