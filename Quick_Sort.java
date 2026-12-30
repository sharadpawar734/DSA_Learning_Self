package Sorting;

public class Quick_Sort {

    static void displayArr(int[] arr){
        for (int val : arr) {
            System.out.print(val +" ");
        }
    }

    static void swap(int[] arr, int x, int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

     static int partition(int[] arr, int st, int end) {
        int pivot = arr[st];                                 //piviot array of start element
        int cnt = 0;

        for (int i = st+1; i <= end; i++){
            if (arr[i] <= pivot) cnt++;                                      //Duplicate lement are left side of piviot
        }
        int pivotIdx = st + cnt;          //pivots index are start puls count

         swap(arr, st, pivotIdx);          //Put Piviot correct postion

         int i = st;
         int j = end;

         //element lesser or equal left of private idx, greter  -> right side of pivotIdx
         while(i < pivotIdx && j > pivotIdx){

             while (arr[i] <= pivot) i++;      //small elemnt < pivot

             while(arr[j] >= pivotIdx) j--;   //bigger element > pivot

             if (i < pivotIdx && j < pivotIdx){
                 swap(arr, i ,j);
                 i++;
                 j--;
             }
         }
         return pivotIdx;
     }

    static void quickSort(int[]arr, int st, int end){

        if (st >= end) return;

        int pi = partition(arr,st, end);
        quickSort(arr, st, pi-1);       //Start position (index 0) to Pivot
        quickSort(arr, pi+1, end);       // Pivot index postion to end last postion element to each other


    }

    public static void main(String[] args){
        int[] arr = {6, 3, 1, 5, 4};
        System.out.println("Array before sorting");
        displayArr(arr);

        System.out.println();
        quickSort(arr, 0,arr.length - 1);
        System.out.println("Array array ");
        displayArr(arr);
    }
}
