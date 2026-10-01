package Array;
//Give 2 integers a and b.swap the 2 given values using sum and difference method
//temp used nahi karych
public class Swapping_Number2 {

    static void Swapping_Number2(int a , int b){
        System.out.println("Original values before the swap");
        System.out.println("a: " +a);
        System.out.println("b: " +b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After swapping values before the swap");
        System.out.println("a: " +a);
        System.out.println("b: " +b);
    }

    public static void main(String[] args) {

        int a = 9;
        int b = 3;

        int[] arr = {1, 2, 3, 4, 5};
        Swapping_Number2(a, b);
    }
}
