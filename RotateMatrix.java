package Array;

import java.util.Scanner;

// Question: Given a square matrix, turn it by 90 degree in a clockwise direction without
// using any extra space.

// | 1 2   3 4 |                | 13 9  5 1 |
// | 5 6   7  8|   --90 dgree-> | 14 10 6 2 |
// | 9 10 11 12|                | 15 11 7 3 |
// | 13 14 15 16|               | 16 12 8 4 |

public class RotateMatrix {
    static void printMatrix(int[][] matrix){       // Print method for print matrics number
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j <  matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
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


    //one dimesional array la reverse karych
    static void reverseArray(int[] arr){

        int i = 0;
        int j = arr.length-1;

        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] =  temp;
            i++;
            j--;
        }
    }

//    n ha row and column same ghato ..yka value madhi
    static void rotate(int [][] matrix, int n){

// traspose method
        transposeInPlace(matrix, n, n);

//  reverse each row of transposed matrix

        for (int i = 0; i < n; i++){
            reverseArray(matrix[i]);
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and column of matrix");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] matrix = new int[r][c];
        int totalElement = r * c;

        System.out.println("Enter " +totalElement + " values");
        for (int i = 0; i < r; i++){
            for (int j = 0; j < c; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println("Input Matrix");
        printMatrix(matrix);

        rotate(matrix, c);

        System.out.println("Rotation of matrix");
        printMatrix(matrix);
    }
}
