import java.lang.reflect.Array;
import java.util.Arrays;

class Addres{

    String streetname;
    String city;

    public Addres(String streetname, String city) {
        this.streetname = streetname;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Addres{" +
                "streetname='" + streetname + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}

class Employ implements  Cloneable{
    String empname;
    Addres addres;

    public Employ(String empname, Addres addres) {
        this.empname = empname;
        this.addres = addres;
    }

    @Override
    protected Object clone() throws  CloneNotSupportedException{
        Addres clonedAddress = new Addres(addres.streetname,addres.city);
        return new Employ(this.empname,clonedAddress);
    }
    @Override
    public String toString() {
        return "Employ{" +
                "empname='" + empname + '\'' +
                ", addres=" + addres +
                '}';
    }
}


public class DeepCopy {
    public static void main(String[] args) throws CloneNotSupportedException {
        int []arr = {1,2,3,4,5,6,7,8,9,10};
        int []clonearr = new int[arr.length];

        for (int i = 0 ;  i < arr.length; i++){
            clonearr[i] = arr[i];
        }

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(clonearr));

        clonearr[0] = 99;
        System.out.println(clonearr[0]);
        System.out.println(arr[0]);


        int [][]twoD = {{1,1,1} , {2,2,2} , {3,3,3}};

        int [][]clone2D = new int[twoD.length][];

        for(int i = 0 ; i < twoD.length; i++){
            clone2D[i]  = Arrays.copyOf(twoD[i],twoD.length);
        }

        clone2D[0][0] = 364;
        twoD[1][1] = 818;

        System.out.println("Original 2D array");
        for (int []a : twoD ){
            System.out.println(Arrays.toString(a));
        }

        System.out.println("Cloned 2D array");
        for (int []a : clone2D){
            System.out.println(Arrays.toString(a));
        }

        Addres addres = new Addres("avenue park","beachhouse uk");


        Employ employ1 = new Employ("franklin",addres);
        Employ employ2 = (Employ) employ1.clone();

        employ2.addres.city = "nexas usa";


        System.out.println(employ1.toString());
        System.out.println(employ2.toString());


    }
}
