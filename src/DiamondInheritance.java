// 2) Diamond problem in java or the Multiple Inheritance

interface A{
    default void show(){
        System.out.println("Hello from Show A");
    }
}

interface B{
    default void show(){
        System.out.println("Hello from Show B");
    }
}

public class DiamondInheritance implements A,B {
    @Override
    public void show() {
        A.super.show();
    }

    public static void main(String[] args) {
        DiamondInheritance diamondInheritance = new DiamondInheritance();
        diamondInheritance.show();
    }
}
