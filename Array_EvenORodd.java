package Array;
//import java.util.Scanner;
//
////Given an array of integers 'a', move all the even integers at the begining of the array followed by all the odd integers.
//// The relative order of odd or even integers does not matter.Return any array that satstifef the condition
////maje yk array aahe tar even number pudh pahije ani odd number last la , ex:[1, 2, 3, 4, 5, 6 ,7 ,8,9]
////manje left side cha pointer and right side cha pointer he number compare kaart pudh yet aani leftside odd asal to swap houn right side la yail ani right side ch pn even asal swap hon left side la yeil
//public class Array_EvenORodd {
//
//
//    static void sortArrayByParity(int[] arr){
//        int n = arr.length;
//
//        int left = 0;
//        int right = n - 1;
//
//        while(left < right){
//            if (arr[left] % 2 == 1 && arr[right] % 2 == 0){   //one reminder aal tar odd aahe tyala right side la swap karych
//                swap(arr , left, right);
//                left++;                            // 0 aal reminder tar even aahe tyala left side la swapp karych
//               right--;
//            }
//
//            if (arr[left] % 2 == 0){            //left side pahile ch even aahe tar pudh index kadhe ja
//              left++;
//            }
//
//            if (arr[right] % 2 == 1){         //right la pahile odd ahe tar pudhch index kade ja
//                right--;
//            }
//        }
//    }
//    static void swap(int[] arr, int i, int j){
//        int temp = arr[i];
//        arr[i] = arr[j];
//        arr[j] = temp;
//    }
//
//    static void printArray(int[] arr){
//        int n = arr.length;
//        for (int i = 0; i < n; i++){
//            System.out.print(arr[i]+ " ");
//        }
//        System.out.println();
//    }
//
//    public static void main(String[] args) {
//        Scanner sc =  new Scanner(System.in);
//        System.out.print("Enter the array size: ");
//        int n = sc.nextInt();
//        int[] arr = new int [n];
//
//        System.out.println("Enter " + n + "elements");
//        for(int i = 0; i < n; i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println("Original array: ");
//        printArray(arr);
//
//        sortArrayByParity(arr);
//
//        System.out.println("Sorted array: ");
//        printArray(arr);
//    }
//}

import java.util.Scanner;

// Given an array of integers 'a', move all the even integers at the beginning of the array followed by all the odd integers.
// The relative order of odd or even integers does not matter. Return any array that satisfies the condition.
public class Array_EvenORodd {

    static void sortArrayByParity(int[] arr) {
        int n = arr.length;

        int left = 0;
        int right = n - 1;

        while (left < right) {
            // जर डावीकडे odd आणि उजवीकडे even असेल, तर swap करा
            if (arr[left] % 2 != 0 && arr[right] % 2 == 0) {
                swap(arr, left, right);
                left++;
                right--;
            }
            // जर डावीकडची संख्या आधीपासूनच even असेल, तर पुढे जा
            else if (arr[left] % 2 == 0) {
                left++;
            }
            // जर उजवीकडची संख्या आधीपासूनच odd असेल, तर मागे या
            else if (arr[right] % 2 != 0) {
                right--;
            }
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void printArray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array: ");
        printArray(arr);

        sortArrayByParity(arr);

        System.out.println("Sorted array: ");
        printArray(arr);

        sc.close(); // Scanner close करणे चांगली सवय आहे
    }
}
