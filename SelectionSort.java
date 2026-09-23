package Sorting;

public class SelectionSort {

    static void selectionSort(int[] arr){
        int n = arr.length;

        for (int i = 0; i < n - 1; i++){  //  i represent current elements index

            //Find the minimum element in undersorted parts of array
            int min_index = i;
            for(int j =  i + 1; j < n; j++){
                if (arr[j] < arr[min_index]){
                    min_index = j;
                }
            }

            //swap current elements and minimum elements -> currents index i will have coorrect elemenets
            //a[min_index],a[i]

            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] =  temp;
        }
    }

    public static void main(String[] args) {

        int[] arr = {7, 4, 5, 1,2};
        selectionSort(arr);

        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
