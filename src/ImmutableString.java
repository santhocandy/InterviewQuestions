
class Immutable{
    private final String name;

    Immutable(String name){
        this.name = name;
    }

    public String returnName(){
        return name;
    }
}

public class ImmutableString {
    public static void main(String[] args) {
        String name = "santhosh";
        Immutable immutable = new Immutable(name);
        name = "dinakar";
        System.out.println(immutable.returnName());

    }
}
