
public class FinalDemo {

    final int speed = 120;

    final void showSpeed(){
        System.out.println("Speed : "+speed);
    }

    @Override
    protected void finalize() throws Throwable{
        System.out.println("finalize() called before GC destroys object");
    }

    public static void main(String[] args) {
        FinalDemo finalDemo = new FinalDemo();

//        finalDemo.speed = 80;

        finalDemo.showSpeed();

        try{
            int a = 10/0;
        }catch (Exception e){
            System.out.println(e);
        }finally {
            System.out.println("Finally block is executed");
        }

        finalDemo = null;

        System.gc();
    }
}
