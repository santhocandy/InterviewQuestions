import java.util.Objects;

class Emp{
    int id;
    Emp(int id){
        this.id = id;
    }

    public boolean equals(Object o){
        return this.id == ((Emp)o).id;
    }
    public int hashCode(){
        return Objects.hash(id);
    }
}


public class HashCodeandEquals {
    public static void main(String[] args) {
        Emp emp1 = new Emp(101);
        Emp emp2 = new Emp(102);
        Emp emp3 = new Emp(101);

        System.out.println(emp1.equals(emp2));
        System.out.println(emp3.equals(emp1));

        System.out.println(emp1.hashCode());
        System.out.println(emp3.hashCode());
    }
}
