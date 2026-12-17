package Recursion;

public class ArrayRecursion3 {

    static int sumOfArray(int[] arr, int idx){

        //base Case
        if (idx == arr.length){
            return 0;
        }

        //recursive work - subproblem
        int smallAns = sumOfArray(arr, idx + 1);

            //self work
            return smallAns + arr[idx];
    }

    public static void main(String[] args){

        int[] arr = {1 , 20, 3, 4};

        System.out.println(sumOfArray(arr, 0));
    }
}
