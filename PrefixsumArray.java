package Array;
//Given an integer array 'a',return the prefix sum/running sum int the same array without creaing a new array
//EX: [2,5,3,6] so smaj ki prefix madhi  index 2 parycnt sum pahihije tar aaray asa disael [2,5,10,6] becuase 2+5+3 = 10

import java.util.Scanner;

public class PrefixsumArray {

    static void printArray(int[] arr){
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int[] makePrefixSumArray(int[] arr){
        int n = arr.length;
        int[] pref = new int[n];

        pref[0] = arr[0];

        for (int i = 1; i < n; i++){
            pref[i] = pref[i - 1] + arr[i];        // pref[i-1] manje prefix[3] = arr[1]+arr[2]+arr[3]
                                                   //prefix[3] = prefix[2] + arr[1] as write karu shktp
        }
        return pref;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size: ");
        int n  = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Input Array");
        printArray(arr);

        int[] pref = makePrefixSumArray(arr);
        printArray(pref);
    }
}
