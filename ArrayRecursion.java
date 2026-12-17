package Recursion;

public class ArrayRecursion {

    static void printArray(int[] arr, int idx){       // arr = 5, 6, 7 ,8

        //Base Case

        if(idx == arr.length){
            return;
        }

        //self work
        System.out.println(arr[idx]);        //print 5

        //recursive work   --sub problem
        printArray(arr, idx+1);        //print 6, 7, 8
    }

    public static void main(String args[]){
        int [] arr = {5 ,6 , 7, 8};
        printArray(arr,3);
    }
}
