import java.util.Arrays;




class Address{
    String address;
    String city;

    public Address(String address, String city) {
        this.address = address;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Address{" +
                "address='" + address + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}

class Emplo implements Cloneable{
    String name;
    Address address;

    Emplo(String name , Address address){
        this.name  = name;
        this.address = address;
    }

    @Override
    protected Object clone() throws  CloneNotSupportedException{
        return super.clone();
    }

    @Override
    public String toString() {
        return "Emplo{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }
}
public class ShallowCopy {
    public static void main(String[] args) throws CloneNotSupportedException {
        int []arr = {1,2,3,4,5};
        // using clone() method
        int []cpyarr = arr.clone();

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(cpyarr));

        // for 1D the shallow copy remains DeepCopy only because of the clone()
        cpyarr[0] = 99;
        System.out.println(arr[0]);

        int [][]arr1 = {{1,2,3},{3,4,5},{6,7,8}};

        int [][]arrcpy = arr1.clone();

        arrcpy[0][0] = 99;
        arr1[0][1] = 199;
        System.out.println("The Original Array : ");

        for(int [] a: arr1){
            for (int e : a){
                System.out.print(e+" ");
            }
            System.out.println(" ");
        }

        System.out.println("The Clone array");
        for(int [] a: arrcpy) {
            for (int e : a) {
                System.out.print(e + " ");
            }
            System.out.println(" ");
        }

        Address address = new Address("20 Mnt rode","Chennai");

        Emplo emplo = new Emplo("Boominathan",address);

        Emplo emplo2 = (Emplo) emplo.clone();

        System.out.println(emplo);

        System.out.println(emplo2);

        emplo2.address.city = "bengaluru";

        System.out.println(emplo);
//
        System.out.println(emplo2);

    }
}
