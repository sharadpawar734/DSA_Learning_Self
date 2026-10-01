package Array;
import java.util.Scanner;

public class Multidimesional_Array {

    static void printArray(int[][] arr){
        for (int i = 0; i < arr.length; i++) {             //row sathi print(pahile index)
            for (int j = 0; j < arr[i].length; j++) {     // index madhle column wale value print hoil
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();  //colun chi value sapli tar new line var new element
        }
    }

    public static void main(String[] args) {
      //  int[][] arr = new int[2][3];   // 2 index ani 3 column aahe

        //method 1
//        arr[0][0] = 1;
//        arr[0][1] = 2;

        //method2: array literal
       // int[][] arr2 = { {3,4,5},
//                         {4,2,5},
//                         {9,3,5} } ;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows");
        int r = sc.nextInt();
        System.out.println("Enter number of column: ");
        int c = sc.nextInt();

        int[][] arr = new int[r][c];      //total = r * c

        System.out.println("Enter " + r*c + "elements" );
        for (int i = 0; i < r; i++){
            for (int j = 0; j < c; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        printArray(arr);
    }
}
