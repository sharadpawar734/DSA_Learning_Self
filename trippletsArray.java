package Array;
//Count the number of triplets whose sum is quals to given value of x
//[1, 4, 5, 6, 3]
//so target  = 12 :- (x + y +  z = 12)
//ans =3 becuae (1 , 5, 3), (4, 5, 3) yachi sum 12 yete

import java.util.Scanner;

public class trippletsArray {

    static int trippletsArray(int[] arr, int target){
        int ans = 0;
        int n = arr.length;
        for (int i =  0; i < n; i++){             //first number find       i satrt hot ye 0 pasun
            for (int j = 0 ;  j < n; j++){         //secound number find    j satrt hot ye 1 pasun
                for(int k  = j+1; k <n; k++){      // thids number finds    l satrt hot ye 2 pasun

                    if(arr[i] + arr[j] + arr[k] == target){
                        ans++;
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size ");

        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter: "+ n + "Element");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter taget sum: ");
        int target = sc.nextInt();

        System.out.println(trippletsArray(arr, target));
    }
}
