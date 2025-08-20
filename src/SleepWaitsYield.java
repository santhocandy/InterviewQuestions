public class SleepWaitsYield {
    public static void main(String[] args) throws InterruptedException {

        Object lock = new Object();

        Thread t1 = new Thread(
                () -> {
                    synchronized (lock){
                        try
                        {
                            System.out.println("Thread-1 Waiting");
                            lock.wait();
                            System.out.println("Thread-1 resumed");
                        } catch (InterruptedException e) {

                        }
                    }
                }
        );


        Thread t2 = new Thread(
                () ->
                {
                    synchronized (lock) {
                        System.out.println("Thread-2 is Notifying");
                        lock.notify();
                    }
                });

        t1.start();
        Thread.sleep(1000);
        t2.start();

        System.out.println("Main is sleeping");
        Thread.sleep(1000);
        System.out.println("main is woke up");

        Thread.yield();
        System.out.println("Main yielded (scheduler may switch thread)");

    }
}
