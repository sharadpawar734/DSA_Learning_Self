package Array;

import java.util.Scanner;

//Give an array 'a' consitency of integer.Return the value that is repeating in this array.If no value is being repated ,return -1
//Ex: [5, 1, 3, 4, 6, 3, 4] ha yk array aahe yacha madh jo first number yail repated zalalea to aaplya la output madhi print karych aahe
public class FirstRepetingnumberofArray {

    static int RepeatingNumber(int[] arr){
        int n =  arr.length;

        //sagalys pair var traval karych tar two loop used karel i and j (outerloop and innerloop)
        for(int i = 0; i <n; i++){                //start to end taversal karel
            for (int j = i + 1; j < n; j++){       //ha loop pair karto ki match hot ki nahi number

                if (arr[i] == arr[j]){       //number match zla tar

                                            // return chi yk khas bat aahe konta method madhi return write kel tar ti purn method to tit h stop karto
                    return arr[i];
                }
            }
        }
        return  -1;   //becuase pair nahi bhetali tar -1 return karto, hai given aahe question madhi

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Array Size");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter "+ n + " elements");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("First Repeating Number: "+RepeatingNumber(arr));
    }
}
