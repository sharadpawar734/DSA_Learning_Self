package Recursion;

import java.util.Scanner;

public class Natural_number {

    static  void printDecreasing(int n){
        // Base Case
        if(n == 1){
            System.out.println(1);
            return;
        }

        //self work
        System.out.println(n);

        //recursive work
        printDecreasing(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        printDecreasing(n);
    }
}
