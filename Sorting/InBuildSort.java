import java.util.*;
import java.util.Arrays;
import java.util.Collections;

public class InBuildSort {
    public static void InBuildSort(Integer arr[]){
        for(int i=0; i<arr.length -1; i++){
            // minpos = min position
            int minPos = i;
            for(int j = i+1; j<arr.length; j++){
                if(arr[minPos] > arr[j]){
                    minPos = j;
                }
            }
            // swap
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }

    public  static void printArr(Integer arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static  void main(String args[]){
        Integer arr[] = {5, 4, 1,3, 2};
        // InBuildSort(arr);
        /* Using built-in sort to ease the sorting process */
        // Arrays.sort(arr);

        /* Using built-in sort to ease the sorting process for collections */

        Arrays.sort(arr, 0, 3, Collections.reverseOrder());
        // Arrays.sort(arr, si, ei, Collections.reverseOrder());

        printArr(arr);
    }
}
