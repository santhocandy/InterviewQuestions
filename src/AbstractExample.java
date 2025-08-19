// 1)
abstract class Payment{
    abstract  void pay(int amount);

}

public class AbstractExample extends Payment{
    @Override
    void pay(int amount){
        System.out.println("The Amount is Paid: "+amount);
    }

    public static void main(String[] args) {
        AbstractExample abstractExample = new AbstractExample();
        abstractExample.pay(200);
    }
}
