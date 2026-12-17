package Recursion;

public class Power {

    static int pow(int p, int q){

        //Base Case
        if(q == 0) return 1;

        //recursive work
        return pow (p, q - 1) * p;  // P ^ q -1 * p = P ^ q
    }

    public static void main(String[] args) {

        System.out.println(pow(5,4));
    }
}
