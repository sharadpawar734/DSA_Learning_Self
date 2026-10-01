package Array;
import java.util.Scanner;

//Find the secound largest element in the given array
//ex:- [9, 8, 9, 6, 9, 5, 8] ha yk array ahe so ya first largest number 9 ye tar aaplya secound largest number dhkavycha ye jas ki 8
//solution minus infinty gheil becuase to aray i ha loop wie check karat jail nai to pahil ki konta number greatest aahe
public class secound_largestElemetArray {

    static int findMax(int[] arr){
        int mx = Integer.MIN_VALUE;                    //ya functipn pahila largest number bhetun jato ye
        for (int i = 0; i <  arr.length; i++){
            if(arr[i] > mx) {
                mx = arr[i];
            }
        }
        return mx;
    }

    static int findSecoundMax(int arr[]){
        int mx = findMax(arr);
                                                     //parat secound time loop chalvala max valued find karan astahi so h secoundmax vale print hoil
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == mx){
                arr[i] = Integer.MIN_VALUE;
            }
        }

        int secoundMax = findMax(arr);
        return secoundMax;
    }

    //logic pahila maximum kadal tar aapn pahili value ignor or kadun takal ani parat loop chalvala so
    // parat secound maximum bhetal aaplyla ..so yala ch array manipulate bolata becuase aapn kahi change karto array madhi ,apl logic
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the element " + n  + "element");

        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("secound Maximum Element: "+findSecoundMax(arr));
    }
}
