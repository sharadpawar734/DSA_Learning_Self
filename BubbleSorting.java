package Sorting;
//1:- we do a Certain no of passes & in every pass, we compare adujecent elements & swap them if
// they are no correct

//every iteration, the longest number in part of array...n - 1 iteration karav lagat
public class BubbleSorting {

    static void bubbuleSort(int[] a){
        int n = a.length;

        for (int i = 0; i < n -1; i++){
            for (int j = 0; j < n- i -1; j++){
                //last i element are already at correct sorted postions,so no need to check then

                if (a[j] > a[j + 1]){
                    //swap - a [j] ,a[j+1],current element secoun lement peksha motha asala tar swap hoil

                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {7,6,5,4,3,2,1};
        bubbuleSort(a);
        for (int i : a){
            System.out.print(i + " ");
        }
    }
}
