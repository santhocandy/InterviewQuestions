

interface Permission{


}

class User implements  Permission{
    String name;

    User(String name){
        this.name = name;
    }
}

public class MarkerInterfaceDemo {
    public static void main(String[] args) {
        User user1 = new User("santhosh");

        if(user1 instanceof Permission){
            System.out.println(user1.name+" has permission");
        }else {
            System.out.println(user1.name+" has no permission");
        }
    }
}
