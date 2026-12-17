package Recursion;

import java.util.ArrayList;

public class FindAllIndices {

    // arr -> 1, 4, 3, 4
    // target -> 4
    // ans (arraylist) -> {1, 3}

    static ArrayList<Integer> allIndices(int[] a, int n , int target, int idx){

        //Base Case
        if (idx >= n){
            return new ArrayList<Integer>();   // return empty arraylist
        }

        ArrayList<Integer> ans = new ArrayList<>();
        //Slef work
        if (a[idx] == target){         // All ans -> 0
            ans.add(idx);
        }

        // recursive work
       ArrayList<Integer> smallAns = allIndices(a, n, target, idx+1);    //small Ans = {1, 3}

        ans.addAll(smallAns);    // {0, 1, 3}
        return ans;
    }

    public static void main(String[] args) {

        int[] a = {1, 2, 4, 4, 5, 4};
        int target = 4;

        int n = a.length;
        ArrayList<Integer> ans = allIndices(a, n, target, 0);
        for (Integer i: ans){              // ans -> all indices (for each loop)
            System.out.println(i);
        }
    }
}
