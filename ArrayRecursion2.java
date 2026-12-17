package Recursion;

public class ArrayRecursion2 {

    static int maxInArray(int[] arr, int idx){

        //Base Case
        if(idx == arr.length-1){
            return arr[idx];
        }

        //Small Problem -> idx + 1, end of the array
        int smallAns = maxInArray(arr, idx+1);            //Cmapare element

        //Self work and final ans
        return Math.max(arr[idx], smallAns);

    }
    public static void main(String[] args){

        int[] arr = {3 , 16, 17, 8, 9};
        System.out.println(maxInArray(arr,0));
    }
}
