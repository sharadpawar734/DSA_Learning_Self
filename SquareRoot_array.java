package Array;
import java.util.Scanner;

//Given an array 'a' sorted in increasing order, return an array of the sequence of each number of the each number sorted in non-deacrasing order
public class SquareRoot_array {

    static void printArray(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }

    static int[] sortSquares(int[] arr){

        int n = arr.length;
        int left = 0, right = n- 1;
        int[] ans = new int[n];
        int k = 0;

        while (left <= right){
            if (Math.abs(arr[left]) > Math.abs(arr[right])){
                ans[k++] = arr[left] * arr[right];
                left++;
            }
            else {
                ans[k++] = arr[right] * arr[right];
                right--;
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int[] arr = new int [n];

        System.out.println("Enter " + n + "elements");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Original array: ");

        int[] ans = sortSquares(arr);
        System.out.println("Sorting of the array: ");
        printArray(ans);
    }
}
