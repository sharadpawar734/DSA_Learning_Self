package Recursion;

import java.util.Scanner;

public class GCD3 {

    static int gcd_itteration(int x, int y){
        if ( y == 0){
            return x;
        }
        return gcd_itteration(y,  x % y);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println(gcd_itteration(x, y));
    }
}
