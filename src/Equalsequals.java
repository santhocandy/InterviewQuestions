import com.sun.security.jgss.GSSUtil;

public class Equalsequals {
    public static void main(String[] args) {

        String name = new String("santhosh");
        String identity = new String("santhosh");

        System.out.println(name == identity); // false
        System.out.println(identity == name);  // false
        System.out.println(name.equals(identity)); // true
        System.out.println(identity.equals(name));  // true

        String s = "hello,welcome";
        String str = "hello,welcome";

        System.out.println(s == str); // true because it is point to same object
        System.out.println(s.equals(str)); // true
    }
}
