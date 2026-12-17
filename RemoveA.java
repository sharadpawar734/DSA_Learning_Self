package Recursion;

import java.util.Scanner;

public class RemoveA {

    // abacx -> Ans bcx
    static String remove_A (String s, int idx){

        //base Case
        if (idx == s.length()) return " ";

        // recursive work
        String smallAns  = remove_A(s, idx+1);       //bcx


        char currChar = s.charAt(idx);
        // self work
       if (currChar != 'a'){
           return currChar + smallAns;    // d + bcx
       } else {
           return smallAns;
       }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        System.out.println(remove_A(s, 0));
    }
}
