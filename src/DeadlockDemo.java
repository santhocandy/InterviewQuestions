import org.w3c.dom.ls.LSOutput;

class Aa{

     synchronized void methodA(Bb b){
        System.out.println("Inside the methodA Thread- 1");
        try{
            Thread.sleep(100);
        } catch (InterruptedException e) {}
        System.out.println("Thread-1 trying to call B.last()");
        b.last();
    }

    synchronized void last(){
        System.out.println("Thread last on method Aa -Thread1");
    }
}



class Bb{
     synchronized void methodB(Aa a){
        System.out.println("Inside the methodB Thread-2");
        try {
            Thread.sleep(100);}
        catch (InterruptedException e) {}
        System.out.println("Thread-2 trying to call A.last()");
        a.last();
    }

    synchronized void last(){
        System.out.println("Thread last on method Bb -- Thread2");
    }
}

public class DeadlockDemo {
    public static void main(String[] args) {
        Aa a = new Aa();
        Bb b = new Bb();

        new Thread(() -> a.methodA(b)).start();

        new Thread(() -> b.methodB(a)).start();
    }
}
