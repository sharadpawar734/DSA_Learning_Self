package Array;

// |1  2  3|                   |1  4  7|
// |4  5  6|   -Swap number->  |2  5  8|
// |7  8  9|                   |3  6  9|
import java.util.Scanner;

public class SwapMatrix {

    static void printMatrix(int[][] matrix){       // Print method for print matrics number
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j <  matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] findTransponse(int[][] matrix,int r, int c) {

        int[][] ans = new int[c][r];

        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                ans[i][j] = matrix[j][i];
            }
        }
        return ans;
    }

    static void transposeInPlace(int[][] matrix, int r, int c){

        for (int i = 0; i < c; i++){
            for (int j = i; j < r; j++){
                //Swap matrix[i][j], matrix[j][i]


                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of row and columns of matrix");
        int r = sc.nextInt();
        int c  = sc.nextInt();

        int[][] matrix = new int[r][c];          //Total element
        int totalElements = r * c;
        System.out.println("Enter "+ totalElements + "values");

        for (int i = 0; i < r; i++){
            for (int j = 0; j < c; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println("Input Matrix");
        printMatrix(matrix);

        System.out.println("Transponse of matrix");
        transposeInPlace(matrix, r, c);
        printMatrix(matrix);
//        int[][] ans = findTransponse(matrix, r , c);
//        printMatrix(ans);
    }
}
