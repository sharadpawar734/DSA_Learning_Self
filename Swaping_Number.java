package Array;
//Give 2 integer a and b. swap 2 given values using temporary variables
public class Swaping_Number {

    static void swap(int a, int b){
        System.out.println("Original values before the swap");
        System.out.println("a: " +a);
        System.out.println("b: " +b);

        int temp = a;       //a value direct b madhi stored keli tar part a chi value b kaun ghetali tar b chi new value deto tymule pahile aapn temp madhi a chi value store karun ghevun natar last la temp la parat call karu
        a = b;         //a =3
        b = temp;        // b = 3

        // a = 3, b = 9
        System.out.println("After swapping values before the swap");
        System.out.println("a: " +a);
        System.out.println("b: " +b);
    }

    public static void main(String[] args) {

        int a = 9;
        int b = 3;
        int[] arr = { 1, 2 ,3, 4, 5};

        swap(a, b);
    }
}
