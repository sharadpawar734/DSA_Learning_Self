package Array;
//Reverse an array consistency of integers values
public class Reverse_array {

    static void printArray(int[] arr){
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int [] reverseArray(int[] arr){
      int n = arr.length;
      int[] ans = new int[n];
      int j = 0;

      //tarvese in origial array in revse direction(back to front)
      // array reverse ne kammi hot jail ani dusra loop aahe j ch to new array stored karal  j wala
        for (int i = n - 1; i >= 0; i--){
            ans[j++] = arr[i];
        }
        return ans;
    }
    public static void main(String[] args) {


        int a = 9;
        int b = 3;
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        int[] ans = reverseArray(arr);
        printArray(ans);
    }
}
