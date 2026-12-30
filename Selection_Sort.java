package Sorting;

public class Selection_Sort {

    static void selectionSort (int[] arr){
        int n = arr.length;

        for (int i = 0; i < n - 1; i++){   //i represent the current index

            //Find the minimum element in unsorted part of array

            int min_index = i;
            for (int j = i + 1; j < n; j++){

                if (arr[j] < arr[min_index]){
                    min_index = j;
                }
            }

            //swap current elements and minimum elements ->  current index i will have correct elements
            // a[min_index], a[i]   .....Swap the elements

            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
         }
    }

    public static void main (String[] args){
        int [] arr = {7 , 4, 5, 1, 2};

        selectionSort(arr);
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
