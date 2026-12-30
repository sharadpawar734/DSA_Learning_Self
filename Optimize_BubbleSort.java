package Sorting;

public class Optimize_BubbleSort {

    static void BubbleSort(int [] a){
        int n = a.length;

        for (int i = 0; i < n -1; i++){
            boolean flag = false;          // has any swapping happened(To check each of passing Ittration swap or not)
            for (int j = 0; j < n - i - 1; j++){

                if (a[j] > a [j + 1]){
                    //swap - a[j], a[j + 1]

                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    flag = true;          //Flag are true when some swap has happened
                }
                if (flag == false){     //Any swap called or not to check ?
                    return;
                }
            }
        }
    }

    public static void main(String[] args){

        int[] a = { 2, 1, 3, 4, 5};
        BubbleSort(a);
        for (int i : a){
            System.out.print(i + " ");
        }
    }
}
