package Array;

import java.util.Scanner;

public class Arraymatrics_Multiply {

    static void printMatrics(int[][] matrix){
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void multiply(int[][] a, int r1, int c1, int[][] b, int r2, int c2){

        //first column pahije  tar r * c chi multiply
        if (c1 != r2) {
            System.out.println("Multiplication not possible - wrong dimension");
            return;
        }

        int[][] mul = new int[r1][c2];

        for (int i = 0; i < r1; i++){        // i reprsent row number
            for (int j = 0; j < c2; j++){    // j represent column number

               /* yk azun loop pahije becuase matrics 2 * 3 aahe ani dusra 2 * 4 aahe
               ashe problem adjust karna sathi ..ani proper solution yeil tya sathi */

                for (int k = 0; k < c1; k++){

                    //mul[i][j] = ith of a * jth  col
                    //j incrsed hot jato 1 to 4 incras hot ast, b madhi clounn ani row fixed hot
                    mul[i][j] += (a[i][k] * b[k][j]);
                }
            }

        }
        System.out.println("Multiplication of 2 matrices");
        printMatrics(mul);
    }

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter the number of the column of matrics: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        int [][] a = new int[r1][c1];
        System.out.println("Enter Matrix vlues: ");
        for (int i = 0; i < r1; i++){
            for (int j = 0; j < c1; j++){
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the number of rows and columns of matixs");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int [][] b =  new int[r2][c2];
        System.out.println("Enter matrics values ");
        for (int i = 0; i < r2; i++){
            for (int j = 0; j < c2; j++){
                b[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrics 1");
        printMatrics(a);
        System.out.println("Matrix 2");
        printMatrics(b);

        multiply(a, r1, c1, b, r2, c2);
    }
}
