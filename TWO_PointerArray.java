package Array;
import

        javax.xml.transform.Source;
import java.util.Scanner;

// Sort an Array consisting of only 0s and 1s
//example: [1 0 0 1 0 1 1 0 0] sort arry karych ahe
public class TWO_PointerArray {


    //method 2:
     static void sortZeroesAndOnes(int[] arr){
         int n = arr.length;

         int left = 0;         //left pasun pointer satrt hoil
         int right =  n-1;      //right pasun pointer start hoil

         while (left < right){    //left kadun 0 print hoil ani right kadun 1 print hoil, jevha yktr yevun colid hot nahi to prynat sort array honar nahi
             if (arr[left] == 1 && arr[right] == 0){
                 swap(arr,left,right);
                 left++;
                 right--;
             }

             if (arr[left] == 0){   //left side var pahile ch zero aahe tar pointer pudh jau dyach
                 left++;
             }

             if (arr[right] == 1){
                 right--;            //left side cha poointer la pahile 1 aahe tar point la magh chalu daych
             }
             printArray(arr);
         }
     }



    static void printArray(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    //method 1
//    static void sortZeroesAndOnes(int[] arr){
//        int n = arr.length;
//        int zeroes = 0;
//        // count of zeroes
//        for (int i = 0; i < n; i++){
//            if (arr[i] == 0){        //array of 0 disal ta incremnt hot rahil
//                zeroes++;
//            }
//        }
//
//
//        for (int i = 0; i < n; i++){
//            if (i < zeroes){
//                arr[i] = 0;               // i ch value zero peksha choti asl tar zero put kar
//            }
//            else {
//                arr[i] = 1;             //nahi tar 1 put kar
//            }
//        }
//    }

    public static void main(String[] args) {      //pahile yk loop var 0 count karu natr count -1 kel tar 1 staore hol

        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int[] arr = new int [n];

        System.out.println("Enter " + n + "elements");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Original array: ");

        printArray(arr);
        sortZeroesAndOnes(arr);
        System.out.println("Sorting of the array: ");
        printArray(arr);
    }
}
