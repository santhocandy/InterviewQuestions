// 3)

abstract class Circle{
    Circle(){
        System.out.println("Print the Circle from the Constructor");
    }
}

public class AbstractClassConstructor extends Circle {

    AbstractClassConstructor() {
        System.out.println("Print the Shape from the Abstract class constructor");
    }

    public static void main(String[] args) {
        AbstractClassConstructor abstractClassConstructor = new AbstractClassConstructor();
    }
}
