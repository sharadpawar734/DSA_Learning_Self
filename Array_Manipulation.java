package Array;
//paterns :Array manipulation
//find the unique number in give Array where all the element are benigs repeated twice with one value beings unique(postive element present aahe)+
//er:- [1, 2, 3, 4, 2, 1, 3]  repeted kadun takyche fkt one aale output dhakvych aahe becuase to  unique aahe
//solution:- i and j two varible varun tarvel kar purn loop var becuase eual pairs ale tyala -1 indicate karych ani urle postive1 ani last fkt postive print karych

import java.util.Scanner;

public class Array_Manipulation {


    static int Array_Manipulation(int[] arr){

        int n = arr.length;

        for (int i = 0; i < n; i++){               //ye sagle loop travel karstil pair sathi te aaplya -1 dhkavych ye
            for (int j = i + 1; j < n; j++){       //repated wale number ingonre karyche
                if (arr[i] == arr[j]){
                    arr[i] = -1;
                    arr[j] =  -1;
                }
            }
        }
        int ans = -1;
        for(int i = 0; i < n; i++){             //je repeted nahi te output show karyche ye
            if (arr[i] > 0){
                ans = arr[i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int n =  sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter: " + n + "element");
        for (int i =0; i < n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Unique element: "+Array_Manipulation(arr));
    }
}
