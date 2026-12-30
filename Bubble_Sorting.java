package Sorting;

public class Bubble_Sorting {

    static void bubleSort(int[] a){
        int n = a.length;


        //n itteration/passes
        for (int i = 0; i < n - 1; i++){
            for (int j = 0; j < n- i - 1;  j++){

                //Last i elements are already at correct sorted postion,
                // so no need to the check them


                if (a[j] > a[j + 1] ){

                    //swap : a[j],  a[j + 1]
                    int temp = a[j];
                    a[j] = a [j +  1];
                    a[j + 1] = temp;
                 }
            }
        }
    }

    public static void main(String [] args){
        int [] a = {7 , 6, 5, 4, 3, 2};
        bubleSort(a);

        for (int i : a){
            System.out.print(i + " ");
        }
    }
}
