package Recursion;

public class IndexRecursion2 {

    static void findAllIndices(int[] a, int n, int target, int idx){

        //base cases
        if (idx >= n){
            return;
        }

        //self work
        if (a[idx] == target){
            System.out.println(idx);
        }

        //recursion work
        findAllIndices(a, n, target, idx+1);    //1 , 2, 3, 4
    }

    public static void main (String[] args){
        int[] a = {1, 2, 3, 2, 2, 5};
        int target = 2;

        int n = a.length;

        findAllIndices(a, n, target, 0);
    }
}
