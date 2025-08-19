class Override1{

    private void show(){
        System.out.println("Hello from Override");
    }
    final void print(){
        System.out.println("This is defined");
    }
    static void display(){
        System.out.println("this is static method");
    }
    public void gethello(){
        System.out.println("Hello Welcome Home");
    }
    Override1(){
        gethello();
    }
}
//
//class Overload1{
//
//}

public class OverrideVsOverload extends Override1{
//    @Override
//    void print(){
//
//    }
//    @Override
//    void show(){
//
//    }
//    @Override
//    void display(){
//
//    }

    public void gethello(){
        super.gethello();
        System.out.println("Hello this is from main");
    }

    public static void main(String[] args) {
     OverrideVsOverload overrideVsOverload = new OverrideVsOverload(); // implicit call
     overrideVsOverload.gethello(); // explicit call
    }
}
