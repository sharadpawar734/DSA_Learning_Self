package Recursion;

public class RecursiveSearch {

    static boolean search(int[] a, int target, int n, int idx){

        //Base Case
        if (idx >= n){
            return false;
        }

        //self work
        if (a[idx] == target){
            return true;
        }

        //recursive work
        if (search(a, n, target, idx+1)){                   //n are array of sizes
            return true;
        }                                  // Boolen mentod used karto simple he pn used karu shkto
        else{                              // return search(a, n, target, idx+1);
            return false;
        }
    }
    public static void main(String[] args){

        int[] a = {10 , 20, 30, 40, 50};

        int target = 40;

        if (search(a,a.length, target, 0)){
            System.out.println("Yes it is present");
        } else{
            System.out.println("No found");
        }
    }
}
