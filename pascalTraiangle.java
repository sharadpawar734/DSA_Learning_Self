package Array;

import java.util.Scanner;

// pascal taringle manje  two number ch varchi  value chi addition  houn khali value ti aste taringle tyala ch passcacl trangle mahnta
// passcle tarngle left and right row same number chi aste( ex 1 any other number)

public class pascalTraiangle {
    static void printMatrix(int[][] matrix){       // Print method for print matrics number
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j <  matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] pascal(int n){
        int [][] ans = new int[n][];  // n number of row asal ani column fix nasnar

        for (int i = 0; i < n; i++){
            // i th row has i + 1 column asal, i ha yk arry one dimesional wala

            ans[i] =  new int[i + 1];
            //1st ans last element of every row is 1

            ans[i][0] = ans[i][i] = 1;

            for (int j = 1; j < i; j++){
                ans[i][j] = ans[i-1][j] + ans[i -1][j - 1];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();

        int[][] ans = pascal(n);
        printMatrix(ans);
    }
}
