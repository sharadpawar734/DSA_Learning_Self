package Recursion;

import java.util.Scanner;

public class SeriesSum {

    // main question - alternet sum method to handle reccursion

    static int serriesSum(int n){
        if (n == 0) return 0;

        if (n %  2 == 0){
            return serriesSum(n - 1) - n;
        }
        else {
            return serriesSum(n - 1) + n;
        }
    }

    static int seriesSum1(int n){
        if (n == 0){
            return 0;
        }
        return seriesSum1(n - 1) + n;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();

        System.out.println(serriesSum(n));
    }
}
