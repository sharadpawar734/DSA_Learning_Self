package Array;
//Find the total number of pairs in the Array whose sum is equal to the given value of x
//taget 7 aahe tar array madhi number store kele vegala index var ashe index size ghyachi tyachi score 7 la ala pahije, yk element geatl index 2 cha tar tycha push elemnt add karych jene ki ans 7 bhetal but index 2 cha maghci value nahi gychi
//[4, 6, 3, 5, 8, 2]

import java.util.Scanner;

public class TargetSumArray {
    static int pairSum(int[] arr, int target){
        int n  = arr.length;
        int ans = 0;

        for (int i = 0; i < n; i++){     //First number ghetala(ex 4)
            for(int j = i + 1; j < n; j++) {  //secound number find karto ye  ?,(3) pasun number add karat jail ,value find sathi
                if (arr[i] + arr[j] == target) {  //
                    ans++;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the array size: ");
        int n  = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the element: " + n + "elemsts");
        for (int i = 0; i < n; i++){
            arr[i] =  sc.nextInt();
        }

        System.out.println("Enter the Target Sum: ");
        int target = sc.nextInt();

        System.out.println(pairSum(arr,target));
    }
}
