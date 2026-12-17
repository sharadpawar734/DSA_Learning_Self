package Recursion;

public class IndexRecurssion {

    //return index of target if target present in array, otherwise return -1
    static int findIndex(int[] a, int n, int target, int idx){

        //base cases
        if (idx >= n) return -1;

        //self work
        if (a[idx] == target) return idx;

        //recursive work
        return findIndex(a, n, target, idx+1);
    }

    //true, flase -> based on exist
    public static void main(String[] args){

        int[] a = {10, 20, 30, 40, 50, 60};
        int target = 40;

        int n = a.length;

        System.out.println(findIndex(a, n, target, 0));
    }
}
